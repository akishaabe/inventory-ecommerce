package com.abesamis.invnms.controller;
import com.abesamis.invnms.model.Product;
import com.abesamis.invnms.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ProductController {
	Logger logger = LoggerFactory.getLogger( ProductController.class);
	@Autowired
	private ProductService productService;
	@GetMapping("/api/product")
	public ResponseEntity<?> listproduct()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Product[] product = productService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(product);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/product")
	public ResponseEntity<?> add(@RequestBody Product product){
		logger.info("Input >> " + product.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Product newproduct = productService.create(product);
			logger.info("created product >> " + newproduct.toString() );
			response = ResponseEntity.ok(newproduct);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve product with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/product")
	public ResponseEntity<?> update(@RequestBody Product product){
		logger.info("Update Input >> product.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Product newproduct = productService.update(product);
			response = ResponseEntity.ok(product);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve product with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/product/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input product id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Product product = productService.get(id);
			response = ResponseEntity.ok(product);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/product/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			productService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
