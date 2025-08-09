package com.main.java.customannotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Retention(RetentionPolicy.CLASS)
@Target(ElementType.TYPE)
@interface ClassOnly {
	String value();
}

@ClassOnly("Stored in .class, invisible to reflection")
public class ClassExample {
	public static void main(String[] args) {
		System.out.println("Running ClassExample...");
		ClassOnly ann = ClassExample.class.getAnnotation(ClassOnly.class);
		System.out.println("Annotation via reflection: " + ann);
	}
}