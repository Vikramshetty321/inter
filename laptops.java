package com.mr360.inter;

public class laptops {

String name;
long price1;
String color;
public laptops(String name, long price, String color) {
	
	this.name = name;
	this.price1 = price;
	this.color = color;
}
@Override
public String toString() {
	return "mainlaptop [name=" + name + ", price=" + price + ", color=" + color + "]";
}


}


