package com.office.calculator;

public class Calculator {
	
	private int a;
	private int b;
	
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	
	public String getOperater(String Seloperater) {
		if (Seloperater.equals("+")) {
			return "CalAdd";
		} else if (Seloperater.equals("-")) {
			return "CalSub";
		} else if (Seloperater.equals("*")) {
			return "CalMul";
		} else if (Seloperater.equals("/")) {
			return "CalDiv";
		}
	}
	
	public int result(String operater) {
		
		
		return result 
	}
	
}
