package com.main.java.customannotations;

@Audited
public class UseAnnotation {

	public static void main(String[] args) {

		UseAnnotation use = new UseAnnotation();

		Class<?> clazz = use.getClass();

		Audited audit = clazz.getAnnotation(Audited.class);

		System.out.println(audit.name());

	}

}
