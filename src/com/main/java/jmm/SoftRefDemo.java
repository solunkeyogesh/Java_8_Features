package com.main.java.jmm;
import java.lang.ref.SoftReference;

public class SoftRefDemo {
    public static void main(String[] args) {
        SoftReference<Person> softRef = new SoftReference<>(new Person("Soft"));
        System.gc();
        if (softRef.get() != null) {
            System.out.println("Still alive: " + softRef.get().name);
        } else {
            System.out.println("Object has been GC'd");
        }
    }
}
