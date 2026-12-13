package com.example.composition;

public class Computer {
    CPU myCPU = new CPU();
    public void start() {
        myCPU.process();
    }
}
