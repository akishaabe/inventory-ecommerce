package com.abesamis.invnms.service;
import com.abesamis.invnms.model.StockLevel;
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
public class StockLevelService {
	Logger logger = LoggerFactory.getLogger(StockLevelService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/stocklevel";

	protected static StockLevelService service= null;
	public static StockLevelService getService(){
		if(service == null){
			service = new StockLevelService();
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

	public StockLevel get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<StockLevel> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, StockLevel.class);
		return response.getBody();
	}

	public StockLevel[] getAll() {
		String url = endpointUrl;
		logger.info("getstocklevels: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<StockLevel[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, StockLevel[].class);
		StockLevel[] stockLevels = response.getBody();
		return stockLevels;
	}

	public StockLevel create(StockLevel stockLevel) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<StockLevel> request = new HttpEntity<>(stockLevel, headers);
		final ResponseEntity<StockLevel> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, StockLevel.class);
		return response.getBody();
	}
	public StockLevel update(StockLevel stockLevel) {
		logger.info("update: " + stockLevel.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<StockLevel> request = new HttpEntity<>(stockLevel, headers);
		final ResponseEntity<StockLevel> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, StockLevel.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<StockLevel> request = new HttpEntity<>(null, headers);
		final ResponseEntity<StockLevel> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, StockLevel.class);
	}
}
