package com.office.calculator;

public class CalAdd implements ICalculator{

	private int calAdd(int n1, int n2) {
		int result = n1 + n2;
		return result;
	}
	
	@Override
	public int operate(int n1, int n2) {
		return calAdd(n1, n2);
	}
	
}
