package com.abesamis.invnms.transform;
import com.abesamis.invnms.entity.ProductData;
import com.abesamis.invnms.model.Product;
import org.springframework.stereotype.Service;
@Service
public class TransformProductServiceImpl implements TransformProductService {
    @Override
    public ProductData transform(Product product){
        ProductData productData = new ProductData();
        productData.setId(product.getId());
        productData.setProductname(product.getProductname());
        //productData.setLastname(product.getLastname());
        //productData.setEmail(product.getEmail());
        //productData.setPhoneNumber(product.getPhoneNumber());
        //productData.setHireDate(product.getHireDate());
        productData.setCategoryId(product.getCategoryId());
        productData.setCategoryName(product.getCategoryName());
        productData.setWarehouseId(product.getWarehouseId());
        productData.setWarehouseName(product.getWarehouseName());
        productData.setStockLevelId(product.getStockLevelId());
        productData.setStockLevelName(product.getStockLevelName());
        productData.setTypeId(product.getTypeId());
        productData.setTypeName(product.getTypeName());
        productData.setStatusId(product.getStatusId());
        productData.setStatusName(product.getStatusName());
       // productData.setAddress(product.getAddress());
       // productData.setCountry(product.getCountry());
       // productData.setState(product.getState());
       // productData.setCity(product.getCity());
       // productData.setDateOfBirth(product.getDateOfBirth());
        productData.setPrice(product.getPrice());
        return productData;
    }
    @Override

    public Product transform(ProductData productData){;
        Product product = new Product();
        product.setId(productData.getId());
        product.setProductname(productData.getProductname());
       // product.setLastname(productData.getLastname());
      //  product.setEmail(productData.getEmail());
      //  product.setPhoneNumber(productData.getPhoneNumber());
      //  product.setHireDate(productData.getHireDate());
        product.setCategoryId(productData.getCategoryId());
        product.setCategoryName(productData.getCategoryName());
        product.setWarehouseId(productData.getWarehouseId());
        product.setWarehouseName(productData.getWarehouseName());
        product.setStockLevelId(productData.getStockLevelId());
        product.setStockLevelName(productData.getStockLevelName());
        product.setTypeId(productData.getTypeId());
        product.setTypeName(productData.getTypeName());
        product.setStatusId(productData.getStatusId());
        product.setStatusName(productData.getStatusName());
     //   product.setAddress(productData.getAddress());
     //   product.setCountry(productData.getCountry());
     //   product.setState(productData.getState());
     //   product.setCity(productData.getCity());
     //   product.setDateOfBirth(productData.getDateOfBirth());
        product.setPrice(productData.getPrice());
        return product;
    }
}
