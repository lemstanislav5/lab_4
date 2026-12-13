package com.example.abstracts;

public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }
    // Абстрактный метод без тела
    abstract double area();

    // Обычный метод:
    public  void printInfo(){
        System.out.println();
    }
}
