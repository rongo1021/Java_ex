package com.office.calculator;

public class CalDiv implements ICalculator{

	private int calDiv(int n1, int n2) {
		int result = n1 / n2;
		return result;
	}

	@Override
	public int operate(int n1, int n2) {
		return calDiv(n1, n2);
	}
	
}
