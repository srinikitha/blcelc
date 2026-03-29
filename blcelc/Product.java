package com.blcelc;

public class Product {
private int productId;
private String productName;
private double price;
private int quantity;

//getters
public int getProductId() {
	return productId;
}
public String getProductName() {
	return productName;
}
public double getPrice() {
	return price;
}
public int getQuantity() {
	return quantity;
}
//setters
public void setProductId(int ProductId) {
	productId=ProductId;
}
public void setProductName(String ProductName) {
	productName=ProductName;
}
public void setPrice(double Price) {
	price=Price;
}
public void setQuantity(int Quantity) {
	quantity=Quantity;
}
//method
public void getData() {
	System.out.println("Product Id:"+productId);
	System.out.println("Product Name"+productName);
	System.out.println("Product Price:"+price);
	System.out.println("Product Quantity:"+quantity);
	
}
}
