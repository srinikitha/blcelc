package com.blcelc;

public class ShoppingCart {

	public static void main(String[] args) {
		Product obj1=new Product();
		Product obj2=new Product();
		obj1.setProductId(345);
		obj1.setProductName("Book");
		obj1.setPrice(30);
		obj1.setQuantity(1000);
		obj2.setProductId(234);
		obj2.setProductName("Bike");
		obj2.setPrice(10000);
		obj2.setQuantity(1);
		System.out.println(obj1.getProductId());
		System.out.println(obj1.getProductName());
		System.out.println(obj1.getPrice());
		System.out.println(obj1.getQuantity());
		System.out.println(obj2.getProductId());
		System.out.println(obj2.getProductName());
		System.out.println(obj2.getPrice());
		System.out.println(obj2.getQuantity());
		

	}

}
