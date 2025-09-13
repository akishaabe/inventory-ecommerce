package com.abesamis.invnms.controller;
import com.abesamis.invnms.model.StockLevel;
import com.abesamis.invnms.service.StockLevelService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class StockLevelController {
	Logger logger = LoggerFactory.getLogger( StockLevelController.class);
	@Autowired
	private StockLevelService stockLevelService;
	@GetMapping("/api/stocklevel")
	public ResponseEntity<?> liststocklevel()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			StockLevel[] stockLevel = stockLevelService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(stockLevel);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/stockLevel")
	public ResponseEntity<?> add(@RequestBody StockLevel stockLevel){
		logger.info("Input >> " + stockLevel.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			StockLevel newStockLevel = stockLevelService.create(stockLevel);
			logger.info("created stockLevel >> " + newStockLevel.toString() );
			response = ResponseEntity.ok(newStockLevel);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve stockLevel with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/stockLevel")
	public ResponseEntity<?> update(@RequestBody StockLevel stockLevel){
		logger.info("Update Input >> stockLevel.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			StockLevel newStockLevel = stockLevelService.update(stockLevel);
			response = ResponseEntity.ok(stockLevel);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve stockLevel with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/stocklevel/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input stocklevel id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			StockLevel stockLevel = stockLevelService.get(id);
			response = ResponseEntity.ok(stockLevel);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/stocklevel/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			stockLevelService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
