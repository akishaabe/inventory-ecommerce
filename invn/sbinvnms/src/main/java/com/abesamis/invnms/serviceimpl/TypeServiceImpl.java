package com.abesamis.invnms.serviceimpl;
import com.abesamis.invnms.entity.TypeData;
import com.abesamis.invnms.model.Type;
import com.abesamis.invnms.repository.TypeDataRepository;
import com.abesamis.invnms.service.TypeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class TypeServiceImpl implements TypeService {
	Logger logger = LoggerFactory.getLogger(TypeServiceImpl.class);
	@Autowired
	TypeDataRepository typeDataRepository;
	@Autowired
	@Override
	public Type[] getAll() {
		List<TypeData> typesData = new ArrayList<>();
		List<Type> types = new ArrayList<>();
		typeDataRepository.findAll().forEach(typesData::add);
		Iterator<TypeData> it = typesData.iterator();
		while(it.hasNext()) {
			TypeData typeData = it.next();
			Type type = new Type();
			type.setId(typeData.getId());
			type.setName(typeData.getName());
			types.add(type);
		}
		Type[] array = new Type[types.size()];
		for  (int i = 0; i< types.size(); i++){
			array[i] = types.get(i);
		}
		return array;
	}
	@Override
	public Type create(Type type) {
		logger.info(" add:Input " + type.toString());
		TypeData typeData = new TypeData();
		typeData.setName(type.getName());
		typeData = typeDataRepository.save(typeData);
		logger.info(" add:Input " + typeData.toString());
			Type newType = new Type();
			newType.setId(typeData.getId());
			newType.setName(typeData.getName());
		return newType;
	}
	@Override
	public Type update(Type type) {
		TypeData typeData = new TypeData();
		typeData.setId(type.getId());
		typeData.setName(type.getName());
		typeData.setCreated(null);
		typeData = typeDataRepository.save(typeData);
		Type newType = new Type();
		newType.setId(typeData.getId());
		newType.setName(typeData.getName());
		return newType;
	}
	@Override
	public Type get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Optional<TypeData> optional = typeDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			TypeData typeData = optional.get();
			Type type = new Type();
			type.setId(typeData.getId());
			type.setName(typeData.getName());
			return type;
		}
		logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		return null;
	}
	@Override
	public void delete(Integer id) {
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<TypeData> optional = typeDataRepository.findById(id);
		if( optional.isPresent()) {
			TypeData typeDatum = optional.get();
			typeDataRepository.delete(typeDatum);
			logger.info(" Success >> " + typeDatum.toString());
		}
		else {
			logger.info(" Failed >> unable to locatetype id:" +  Integer.toString(id));
		}
	}
}
