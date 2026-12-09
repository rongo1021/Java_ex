package com.office.calculater;

public class Calculater {

	int firstNum = 0;
	
	String operator = "";
	
	int secondNum = 0;
	
	int result = 0;
	
	
	public void addFunction() {
		result = firstNum + secondNum;
		System.out.println(result);
	}
	
	public void subFunction() {
		result = firstNum - secondNum;
		System.out.println(result);
	}
	
	public void mulFunction() {
		result = firstNum * secondNum;
		System.out.println(result);
	}
	
	public void divFunction() {
		result = firstNum / secondNum;
		System.out.println(result);
	}
	
	public void execute() {
		switch (operator) {
		case "+":
			addFunction();
			break;
		case "-":
			subFunction();
			break;
		case "*":
			mulFunction();
			break;
		case "/":
			divFunction();
			break;
		default:
			break;
		}
	}
}
