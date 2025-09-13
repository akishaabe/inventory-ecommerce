package com.abesamis.invnms.repository;
import com.abesamis.invnms.entity.ProductData;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductDataRepository extends CrudRepository<ProductData,Integer> {
    List<ProductData> findAllByWarehouseId(int warehouseId);
}