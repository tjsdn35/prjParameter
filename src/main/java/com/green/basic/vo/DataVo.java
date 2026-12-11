package com.green.basic.vo;

public class DataVo {
	// Fields
	private String 	a;
	private int    	b;
	
	// Constructor
	public DataVo() {}
	public DataVo(String a, int b) {
		super();
		this.a = a;
		this.b = b;
	}
	
	//Getter/Setter
	public String getA() {
		return a;
	}
	public void setA(String a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	
	// toString
	@Override
	public String toString() {
		return "DataVo [a=" + a + ", b=" + b + "]";
	}
	
	
	
}
