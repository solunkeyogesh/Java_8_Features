package com.main.java.customannotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target(ElementType.TYPE)
@interface SourceOnly {
	String value();
}

@SourceOnly("Compile-time metadata")
public class SourceExample {
	public static void main(String[] args) {
		System.out.println("Running SourceExample...");
		SourceOnly ann = SourceExample.class.getAnnotation(SourceOnly.class);
		System.out.println("Annotation via reflection: " + ann);
	}
}