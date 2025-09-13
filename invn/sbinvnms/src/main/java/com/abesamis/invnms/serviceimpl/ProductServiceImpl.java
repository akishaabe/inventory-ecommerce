package com.abesamis.invnms.serviceimpl;
import com.abesamis.invnms.entity.ProductData;
import com.abesamis.invnms.model.Product;
import com.abesamis.invnms.repository.ProductDataRepository;
import com.abesamis.invnms.service.ProductService;
import com.abesamis.invnms.transform.TransformProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ProductServiceImpl implements ProductService {
	Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);
	@Autowired
	ProductDataRepository productDataRepository;
	@Autowired
	TransformProductService transformProductService;
	@Override
	public Product[] getAll() {
		List<ProductData> productsData = new ArrayList<>();
		List<Product> products = new ArrayList<>();
		productDataRepository.findAll().forEach(productsData::add);
		Iterator<ProductData> it = productsData.iterator();
		while(it.hasNext()) {
			ProductData productData = it.next();
			Product product = transformProductService.transform(productData);
			products.add(product);
		}
		Product[] array = new Product[products.size()];
		for  (int i=0; i<products.size(); i++){
			array[i] = products.get(i);
		}
		return array;
	}
	@Override
	public Product create(Product product) {
		logger.info(" add:Input " + product.toString());
		ProductData productData = transformProductService.transform(product);
		productData = productDataRepository.save(productData);
		logger.info(" add:Input " + productData.toString());
			Product newProduct = transformProductService.transform(productData);
		return newProduct;
	}
	@Override
	public Product update(Product product) {
		Product newProduct = null;
		 Optional<ProductData> optional  = productDataRepository.findById(product.getId());
		if(optional.isPresent()){
			ProductData productData = transformProductService.transform(product);
			productData.setCreated(optional.get().getCreated());
			productData = productDataRepository.save(productData);
			newProduct = transformProductService.transform(productData);
		}
		else{
			logger.error("Entity with id not found");
		}
		return newProduct;
	}
	@Override
	public Product get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Optional<ProductData> optional = productDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			ProductData productData = optional.get();
			Product product = transformProductService.transform(productData);
			return product;
		}
		logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		return null;
	}
	@Override
	public void delete(Integer id) {
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ProductData> optional = productDataRepository.findById(id);
		if( optional.isPresent()) {
			ProductData productDatum = optional.get();
			productDataRepository.delete(productDatum);
			logger.info(" Success >> " + productDatum.toString());
		}
		else {
			logger.info(" Failed >> unable to locate product id:" +  Integer.toString(id));
		}
	}
}
