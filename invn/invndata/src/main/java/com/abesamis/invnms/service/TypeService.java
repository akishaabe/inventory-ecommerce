package com.abesamis.invnms.service;
import com.abesamis.invnms.model.Type;

public interface TypeService {
	Type[] getAll() throws Exception;
	Type get(Integer id) throws Exception;
	Type create(Type type) throws Exception;
	Type update(Type type) throws Exception;
	void delete(Integer id) throws Exception;
}
