package com.abesamis.invnms.model;
import lombok.Data;

@Data
public class Product {
	int id;
	String productname;
	// String lastname;
	//String email;
	//String phoneNumber;
	//Date hireDate;
	int categoryId;
	String categoryName;
	int warehouseId;
	String warehouseName;
	int stockLevelId;
	String stockLevelName;
	int typeId;
	String typeName;
	int statusId;
	String statusName;
	double price;
	@Override
	public String toString(){
		return productname ;
	}
}
