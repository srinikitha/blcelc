package com.blcelc;

public class PayrollSystem {

	public static void main(String[] args) {
		Employee obj=new Employee();
		obj.setEmployeeId(104);
		obj.setEmployeeName("nikitha");
		obj.setSalary(50000);
		System.out.println(obj.getEmployeeId());
		System.out.println(obj.getEmployeeName());
		System.out.println(obj.getSalary());
		
		

	}

}
