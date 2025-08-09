package com.main.java.jmm;
import java.lang.ref.WeakReference;

public class WeakRefDemo {
    public static void main(String[] args) {
        WeakReference<Person> weakRef = new WeakReference<>(new Person("Weak"));
        if (weakRef.get() != null) {
            System.out.println("Still alive: " + weakRef.get().name);
        } else {
            System.out.println("Object has been GC'd");
        }
        System.gc();
        if (weakRef.get() != null) {
            System.out.println("Still alive: " + weakRef.get().name);
        } else {
            System.out.println("Object has been GC'd");
        }
    }
}
