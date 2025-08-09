package com.main.java.jmm;
public class MemoryDemo {

    public static void main(String[] args) {
        int a = 100; // Stored in Stack
        Person p = new Person("Yogesh"); // Reference in Stack, object in Heap
        p.sayHello();
    }
}
class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }

    public void sayHello() {
        System.out.println("Hello from " + name);
    }
}

