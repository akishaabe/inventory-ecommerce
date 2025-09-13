package com.abesamis.invnms.serviceimpl;
import com.abesamis.invnms.entity.WarehouseData;
import com.abesamis.invnms.model.Warehouse;
import com.abesamis.invnms.repository.WarehouseDataRepository;
import com.abesamis.invnms.service.WarehouseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class WarehouseServiceImpl implements WarehouseService {
	Logger logger = LoggerFactory.getLogger(WarehouseServiceImpl.class);
	@Autowired
	WarehouseDataRepository warehouseDataRepository;
	@Autowired
	@Override
	public Warehouse[] getAll() {
		List<WarehouseData> warehousesData = new ArrayList<>();
		List<Warehouse> warehouses = new ArrayList<>();
		warehouseDataRepository.findAll().forEach(warehousesData::add);
		Iterator<WarehouseData> it = warehousesData.iterator();
		while(it.hasNext()) {
			WarehouseData warehouseData = it.next();
			Warehouse warehouse = new Warehouse();
			warehouse.setId(warehouseData.getId());
			warehouse.setName(warehouseData.getName());
			warehouses.add(warehouse);
		}
		Warehouse[] array = new Warehouse[warehouses.size()];
		for  (int i = 0; i< warehouses.size(); i++){
			array[i] = warehouses.get(i);
		}
		return array;
	}
	@Override
	public Warehouse create(Warehouse warehouse) {
		logger.info(" add:Input " + warehouse.toString());
		WarehouseData warehouseData = new WarehouseData();
		warehouseData.setName(warehouse.getName());
		warehouseData = warehouseDataRepository.save(warehouseData);
		logger.info(" add:Input " + warehouseData.toString());
			Warehouse newWarehouse = new Warehouse();
			newWarehouse.setId(warehouseData.getId());
			newWarehouse.setName(warehouseData.getName());
		return newWarehouse;
	}
	@Override
	public Warehouse update(Warehouse warehouse) {
		WarehouseData warehouseData = new WarehouseData();
		warehouseData.setId(warehouse.getId());
		warehouseData.setName(warehouse.getName());
		warehouseData.setCreated(null);
		warehouseData = warehouseDataRepository.save(warehouseData);
		Warehouse newWarehouse = new Warehouse();
		newWarehouse.setId(warehouseData.getId());
		newWarehouse.setName(warehouseData.getName());
		return newWarehouse;
	}
	@Override
	public Warehouse get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Optional<WarehouseData> optional = warehouseDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			WarehouseData warehouseData = optional.get();
			Warehouse warehouse = new Warehouse();
			warehouse.setId(warehouseData.getId());
			warehouse.setName(warehouseData.getName());
			return warehouse;
		}
		logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		return null;
	}
	@Override
	public void delete(Integer id) {
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<WarehouseData> optional = warehouseDataRepository.findById(id);
		if( optional.isPresent()) {
			WarehouseData warehouseDatum = optional.get();
			warehouseDataRepository.delete(warehouseDatum);
			logger.info(" Success >> " + warehouseDatum.toString());
		}
		else {
			logger.info(" Failed >> unable to locatewarehouse id:" +  Integer.toString(id));
		}
	}
}
