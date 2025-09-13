package com.abesamis.invnms.serviceimpl;
import com.abesamis.invnms.entity.StockLevelData;
import com.abesamis.invnms.model.StockLevel;
import com.abesamis.invnms.repository.StockLevelDataRepository;
import com.abesamis.invnms.service.StockLevelService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class StockLevelServiceImpl implements StockLevelService {
	Logger logger = LoggerFactory.getLogger(StockLevelServiceImpl.class);
	@Autowired
	StockLevelDataRepository stockLevelDataRepository;
	@Autowired
	@Override
	public StockLevel[] getAll() {
		List<StockLevelData> stocklevelsData = new ArrayList<>();
		List<StockLevel> stockLevels = new ArrayList<>();
		stockLevelDataRepository.findAll().forEach(stocklevelsData::add);
		Iterator<StockLevelData> it = stocklevelsData.iterator();
		while(it.hasNext()) {
			StockLevelData stockLevelData = it.next();
			StockLevel stockLevel = new StockLevel();
			stockLevel.setId(stockLevelData.getId());
			stockLevel.setName(stockLevelData.getName());
			stockLevels.add(stockLevel);
		}
		StockLevel[] array = new StockLevel[stockLevels.size()];
		for  (int i = 0; i< stockLevels.size(); i++){
			array[i] = stockLevels.get(i);
		}
		return array;
	}
	@Override
	public StockLevel create(StockLevel stockLevel) {
		logger.info(" add:Input " + stockLevel.toString());
		StockLevelData stockLevelData = new StockLevelData();
		stockLevelData.setName(stockLevel.getName());
		stockLevelData = stockLevelDataRepository.save(stockLevelData);
		logger.info(" add:Input " + stockLevelData.toString());
			StockLevel newStockLevel = new StockLevel();
			newStockLevel.setId(stockLevelData.getId());
			newStockLevel.setName(stockLevelData.getName());
		return newStockLevel;
	}
	@Override
	public StockLevel update(StockLevel stockLevel) {
		StockLevelData stockLevelData = new StockLevelData();
		stockLevelData.setId(stockLevel.getId());
		stockLevelData.setName(stockLevel.getName());
		stockLevelData.setCreated(null);
		stockLevelData = stockLevelDataRepository.save(stockLevelData);
		StockLevel newStockLevel = new StockLevel();
		newStockLevel.setId(stockLevelData.getId());
		newStockLevel.setName(stockLevelData.getName());
		return newStockLevel;
	}
	@Override
	public StockLevel get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Optional<StockLevelData> optional = stockLevelDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			StockLevelData stockLevelData = optional.get();
			StockLevel stockLevel = new StockLevel();
			stockLevel.setId(stockLevelData.getId());
			stockLevel.setName(stockLevelData.getName());
			return stockLevel;
		}
		logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		return null;
	}
	@Override
	public void delete(Integer id) {
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<StockLevelData> optional = stockLevelDataRepository.findById(id);
		if( optional.isPresent()) {
			StockLevelData stocklevelDatum = optional.get();
			stockLevelDataRepository.delete(stocklevelDatum);
			logger.info(" Success >> " + stocklevelDatum.toString());
		}
		else {
			logger.info(" Failed >> unable to locatestocklevel id:" +  Integer.toString(id));
		}
	}
}
