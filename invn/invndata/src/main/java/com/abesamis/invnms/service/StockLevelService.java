package com.abesamis.invnms.service;
import com.abesamis.invnms.model.StockLevel;

public interface StockLevelService {
	StockLevel[] getAll() throws Exception;
	StockLevel get(Integer id) throws Exception;
	StockLevel create(StockLevel stockLevel) throws Exception;
	StockLevel update(StockLevel stockLevel) throws Exception;
	void delete(Integer id) throws Exception;
}
