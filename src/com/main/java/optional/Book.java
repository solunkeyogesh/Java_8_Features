package com.main.java.optional;

import java.util.Arrays;

public record Book(String title, String genre, int sales, String category, Author[] authors) {
    @Override
    public String toString() {
        return "📘 " + title + " | Genre: " + genre + " | Sales: " + sales + 
               " | Category: " + category + " | Authors: " + Arrays.toString(authors);
    }
}
