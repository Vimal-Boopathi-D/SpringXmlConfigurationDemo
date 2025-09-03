package com.vibo;

public class Laptop implements Computer{

    @Override
    public void code() {
        System.out.println("Code using Laptop");
    }
    //
    public Laptop() {
        System.out.println("Laptop object created");
    }
}
