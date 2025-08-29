package com.comcast.code.exercise;

public class Fruits {
	private String name,color, shape;
	private int size, days;

	public Fruits(String name, int size, String color, String shape, int days) {
		super();
		this.name = name;
		this.color = color;
		this.size = size;
		this.shape = shape;
		this.days = days;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public String getShape() {
		return shape;
	}

	public void setShape(String shape) {
		this.shape = shape;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	
	
	
}
