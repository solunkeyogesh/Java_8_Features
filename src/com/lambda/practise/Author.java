package com.lambda.practise;
public record Author(String name, String nationality) {
    @Override
    public String toString() {
        return name + " (" + nationality + ")";
    }
}