package com.blcelc;

public class Library {

	public static void main(String[] args) {
		Book obj=new Book();
		obj.setBookId(112);
		obj.setTitle("Amma diary lo konni pageelu");
		obj.setAuthor("Ravi Manthri");
		obj.setPrice(280);
		System.out.println(obj.getBookId());
		System.out.println(obj.getTitle());
		System.out.println(obj.getAuthor());
		System.out.println(obj.getPrice());

	}

}
