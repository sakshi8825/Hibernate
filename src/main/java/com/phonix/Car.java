package com.phonix;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="carcontainment")

public class Car {
	@Id
	@Column(name="modelnumber")
	int modelNo;
	String company;
	float price;
	String color;
	@Embedded
	
	CustomDate manufacturing;
	
	
	public Car()
	{
		
	}
	public Car(int v1,String v2,float v3,String v4,CustomDate v5)
	{
		modelNo=v1;
		company=v2;
		price=v3;
		color=v4;
		manufacturing=v5;
	}
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public CustomDate getManufacturing() {
		return manufacturing;
	}
	public void setManufacturing(CustomDate manufacturing) {
		this.manufacturing = manufacturing;
	}
	

}
