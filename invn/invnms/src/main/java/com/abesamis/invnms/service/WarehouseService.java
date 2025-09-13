package com.abesamis.invnms.service;
import com.abesamis.invnms.model.Warehouse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class WarehouseService {
	Logger logger = LoggerFactory.getLogger(WarehouseService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/warehouse";

	protected static WarehouseService service= null;
	public static WarehouseService getService(){
		if(service == null){
			service = new WarehouseService();
		}
		return service;
	}

	RestTemplate restTemplate = null;
	public RestTemplate getRestTemplate() {
		if(restTemplate == null) {
		restTemplate = new RestTemplate();
			List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
			MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
			converter.setSupportedMediaTypes(Collections.singletonList(MediaType.APPLICATION_JSON));
			messageConverters.add(converter);
			restTemplate.setMessageConverters(messageConverters);
		}
		return restTemplate;
	}

	public Warehouse get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Warehouse> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Warehouse.class);
		return response.getBody();
	}

	public Warehouse[] getAll() {
		String url = endpointUrl;
		logger.info("getwarehouses: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Warehouse[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Warehouse[].class);
		Warehouse[] warehouses = response.getBody();
		return warehouses;
	}

	public Warehouse create(Warehouse warehouse) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Warehouse> request = new HttpEntity<>(warehouse, headers);
		final ResponseEntity<Warehouse> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, Warehouse.class);
		return response.getBody();
	}
	public Warehouse update(Warehouse warehouse) {
		logger.info("update: " + warehouse.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Warehouse> request = new HttpEntity<>(warehouse, headers);
		final ResponseEntity<Warehouse> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, Warehouse.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Warehouse> request = new HttpEntity<>(null, headers);
		final ResponseEntity<Warehouse> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, Warehouse.class);
	}
}
