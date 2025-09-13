package com.abesamis.invnms.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "product_data")
public class ProductData {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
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

	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+08:00")
	private Date lastUpdated;


	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+08:00")
	private Date created;

}
