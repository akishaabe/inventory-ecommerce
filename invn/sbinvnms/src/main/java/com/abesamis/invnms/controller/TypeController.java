package com.abesamis.invnms.controller;
import com.abesamis.invnms.model.Type;
import com.abesamis.invnms.service.TypeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class TypeController {
	Logger logger = LoggerFactory.getLogger( TypeController.class);
	@Autowired
	private TypeService typeService;
	@GetMapping("/api/type")
	public ResponseEntity<?> listtype()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Type[] type = typeService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(type);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/type")
	public ResponseEntity<?> add(@RequestBody Type type){
		logger.info("Input >> " + type.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Type newType = typeService.create(type);
			logger.info("created type >> " + newType.toString() );
			response = ResponseEntity.ok(newType);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve type with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/type")
	public ResponseEntity<?> update(@RequestBody Type type){
		logger.info("Update Input >> type.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Type newType = typeService.update(type);
			response = ResponseEntity.ok(type);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve type with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/type/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input type id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Type type = typeService.get(id);
			response = ResponseEntity.ok(type);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/type/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			typeService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
