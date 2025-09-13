package com.abesamis.invnms.model;
import lombok.Data;

@Data
public class Type {
	int id;
	String name;
	@Override
	public String toString(){
		return name;
	}
}
