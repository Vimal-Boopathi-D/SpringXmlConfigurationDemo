package com.vibo;

public class Person{
    int age;
    Computer com; //either laptop or desktop is used
    //getters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public void display(){
        com.code();
    }
}
