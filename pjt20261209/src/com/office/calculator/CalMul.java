package com.office.calculator;

public class CalMul implements ICalculator{

	private int calMul(int n1, int n2) {
		int result = n1 * n2;
		return result;
	}
	
	@Override
	public int operate(int n1, int n2) {
		return calMul(n1, n2);
	}
	
}
