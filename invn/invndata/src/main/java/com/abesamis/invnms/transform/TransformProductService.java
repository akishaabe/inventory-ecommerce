package com.abesamis.invnms.transform;
import com.abesamis.invnms.entity.ProductData;
import com.abesamis.invnms.model.Product;
public interface TransformProductService {
	ProductData transform(Product product);
	Product transform(ProductData productData);
}
