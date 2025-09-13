package com.abesamis.invnms.controller;
import com.abesamis.invnms.model.Warehouse;
import com.abesamis.invnms.service.WarehouseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class WarehouseController {
	Logger logger = LoggerFactory.getLogger( WarehouseController.class);
	@Autowired
	private WarehouseService warehouseService;
	@GetMapping("/api/warehouse")
	public ResponseEntity<?> listWarehouse()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Warehouse[] warehouse = warehouseService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(warehouse);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/warehouse")
	public ResponseEntity<?> add(@RequestBody Warehouse warehouse){
		logger.info("Input >> " + warehouse.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Warehouse newWarehouse = warehouseService.create(warehouse);
			logger.info("created warehouse >> " + newWarehouse.toString() );
			response = ResponseEntity.ok(newWarehouse);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve warehouse with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/warehouse")
	public ResponseEntity<?> update(@RequestBody Warehouse warehouse){
		logger.info("Update Input >> warehouse.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Warehouse newWarehouse = warehouseService.update(warehouse);
			response = ResponseEntity.ok(warehouse);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve warehouse with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/warehouse/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input warehouse id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Warehouse warehouse = warehouseService.get(id);
			response = ResponseEntity.ok(warehouse);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/warehouse/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			warehouseService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
