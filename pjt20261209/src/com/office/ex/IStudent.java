package com.office.ex;

public interface IStudent {

	// 기능: 추상 메서드만 올 수 있다.
	// 추상 메서드: 메서드가 구체화 되면 안된다.
	
	// 인터페이스내부에서는 메서드의 선언부만 있어야 한다. 구체화된 실행부가 올 수 없다.
	
	public void printInfo();
	public void doExample();
	
}
