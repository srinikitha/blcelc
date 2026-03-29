package com.blcelc;

public class CarRentalService {

	public static void main(String[] args) {
		Car obj=new Car();
		obj.setCarId(200);
		obj.setBrand("Elite Motors");
		obj.setModel("Tesla");
		obj.setRentalPricePerDay(10000);
		System.out.println(obj.getCarId());
		System.out.println(obj.getBrand());
		System.out.println(obj.getModel());
		System.out.println(obj.getRentalPricePerDay());
	}

}
