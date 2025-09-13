package com.abesamis.invnms.serviceimpl;
import com.abesamis.invnms.entity.CategoryData;
import com.abesamis.invnms.model.Category;
import com.abesamis.invnms.repository.CategoryDataRepository;
import com.abesamis.invnms.service.CategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class CategoryServiceImpl implements CategoryService {
	Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);
	@Autowired
	CategoryDataRepository categoryDataRepository;
	@Autowired
	@Override
	public Category[] getAll() {
		List<CategoryData> categorysData = new ArrayList<>();
		List<Category> categories = new ArrayList<>();
		categoryDataRepository.findAll().forEach(categorysData::add);
		Iterator<CategoryData> it = categorysData.iterator();
		while(it.hasNext()) {
			CategoryData categoryData = it.next();
			Category category = new Category();
			category.setId(categoryData.getId());
			category.setName(categoryData.getName());
			categories.add(category);
		}
		Category[] array = new Category[categories.size()];
		for  (int i = 0; i< categories.size(); i++){
			array[i] = categories.get(i);
		}
		return array;
	}
	@Override
	public Category create(Category category) {
		logger.info(" add:Input " + category.toString());
		CategoryData categoryData = new CategoryData();
		categoryData.setName(category.getName());
		categoryData = categoryDataRepository.save(categoryData);
		logger.info(" add:Input " + categoryData.toString());
			Category newCategory = new Category();
			newCategory.setId(categoryData.getId());
			newCategory.setName(categoryData.getName());
		return newCategory;
	}
	@Override
	public Category update(Category category) {
		CategoryData categoryData = new CategoryData();
		categoryData.setId(category.getId());
		categoryData.setName(category.getName());
		categoryData.setCreated(null);
		categoryData = categoryDataRepository.save(categoryData);
		Category newCategory = new Category();
		newCategory.setId(categoryData.getId());
		newCategory.setName(categoryData.getName());
		return newCategory;
	}
	@Override
	public Category get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Optional<CategoryData> optional = categoryDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			CategoryData categoryData = optional.get();
			Category category = new Category();
			category.setId(categoryData.getId());
			category.setName(categoryData.getName());
			return category;
		}
		logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		return null;
	}
	@Override
	public void delete(Integer id) {
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<CategoryData> optional = categoryDataRepository.findById(id);
		if( optional.isPresent()) {
			CategoryData categoryDatum = optional.get();
			categoryDataRepository.delete(categoryDatum);
			logger.info(" Success >> " + categoryDatum.toString());
		}
		else {
			logger.info(" Failed >> unable to locatecategory id:" +  Integer.toString(id));
		}
	}
}
