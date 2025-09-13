package com.abesamis.invnms.service;
import com.abesamis.invnms.model.Warehouse;

public interface WarehouseService {
	Warehouse[] getAll() throws Exception;
	Warehouse get(Integer id) throws Exception;
	Warehouse create(Warehouse warehouse) throws Exception;
	Warehouse update(Warehouse warehouse) throws Exception;
	void delete(Integer id) throws Exception;
}
