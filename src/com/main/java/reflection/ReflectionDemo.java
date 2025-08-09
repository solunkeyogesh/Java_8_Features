package com.main.java.reflection;

import java.lang.reflect.*;

public class ReflectionDemo {
	public static void main(String[] args) throws Exception {

		Person person = new Person();
		
		person.sayHello();

		Class<?> clazz = person.getClass();
		Object obj = clazz.getDeclaredConstructor().newInstance();

		// Change private field value
		Field nameField = clazz.getDeclaredField("name");
		nameField.setAccessible(true);
		nameField.set(obj, "Yogesh");

		// Call method
		Method method = clazz.getMethod("sayHello");
		method.invoke(obj);
	}
}
