package com.phonix;

import jakarta.persistence.Embeddable;

@Embeddable
public class CustomDate {
	
	int dd;
	int mm;
	int yy;
	
	public CustomDate()
	{
		
	}
	public CustomDate(int v1, int v2, int v3)
	{
		dd=v1;
		mm=v2;
		yy=v3;
	}
	public int getDd() {
		return dd;
	}
	public void setDd(int dd) {
		this.dd = dd;
	}
	public int getMm() {
		return mm;
	}
	public void setMm(int mm) {
		this.mm = mm;
	}
	public int getYy() {
		return yy;
	}
	public void setYy(int yy) {
		this.yy = yy;
	}
   
}
