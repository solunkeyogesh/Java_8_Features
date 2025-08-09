package com.java8.stream_api;
public record Person(String name, int age,String gender) {
 
    public String toString() {
        return name + " (" + age + ", " + gender + ")";
    }
 
}
