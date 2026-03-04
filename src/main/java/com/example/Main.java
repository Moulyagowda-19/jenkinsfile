package com.example;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello, Gradle Java Application!");

        // Example usage of Gson
        Gson gson = new Gson();
        String json = gson.toJson("DevOps Lab");
        System.out.println("JSON Output: " + json);
    }
}
