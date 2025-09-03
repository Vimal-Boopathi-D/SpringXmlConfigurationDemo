package com.vibo;

public class Employee {
    int idNo;
    String name;
    String role;
    Address address; //set using ref

    public Employee(int idNo, String name, String role, Address address) {
        this.idNo = idNo;
        this.name = name;
        this.role = role;
        this.address = address;
    }

    public String display() {
        return "Employee{" +
                "idNo=" + idNo +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' + ", city='"+address.getCity()+'\''+", state='"+address.getState()+'\''+
                '}';

    }
}
