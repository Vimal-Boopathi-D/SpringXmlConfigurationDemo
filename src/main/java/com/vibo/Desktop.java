package com.vibo;

public class Desktop implements Computer{
    @Override
    public void code() {
        System.out.println("Code using Desktop");
    }
    //
    public Desktop() {
        System.out.println("Desktop object created");
    }
}
