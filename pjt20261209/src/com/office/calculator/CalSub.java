package com.office.calculator;

public class CalSub implements ICalculator{

	private int calSub(int n1, int n2) {
		int result = n1 - n2;
		return result;
	}
	
	@Override
	public int operate(int n1, int n2) {
		return calSub(n1, n2);		
	}
	
}
