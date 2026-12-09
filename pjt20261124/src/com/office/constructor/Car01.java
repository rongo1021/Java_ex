package com.office.constructor;

import java.util.Objects;

public class Car01 {

	private int size;
	private int displacenet;
	private int price;
	private int weight;
	private String name;
	
	public Car01() {
		// TODO Auto-generated constructor stub
	}
	
	public Car01(int size, int displacenet, int price, int weight, String name) {
		this.size = size;
		this.displacenet = displacenet;
		this.price = price;
		this.weight = weight;
		this.name = name;
	}

	public Car01(int size, int displacenet) {
		this.size = size;
		this.displacenet = displacenet;
	}

	public Car01(int size) {
		this.size = size;
	}

	public int getSize() {
		return size;
	}
	
	public void setSize(int size) {
		this.size = size;
	}

	public int getDisplacenet() {
		return displacenet;
	}

	public void setDisplacenet(int displacenet) {
		this.displacenet = displacenet;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	
}
