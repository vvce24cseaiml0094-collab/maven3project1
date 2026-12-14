package com.example;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        App obj = new App();

        System.out.println("Maven Project Started");

        System.out.println("Addition: " + obj.add(10, 20));
        System.out.println("Subtraction: " + obj.subtract(20, 10));
        System.out.println("Multiplication: " + obj.multiply(5, 4));
    }
}