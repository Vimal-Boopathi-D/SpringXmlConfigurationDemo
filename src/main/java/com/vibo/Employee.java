package com.vibo;

public class Employee {
    int idNo;
    String name;
    String role;
    Address address;

    public Employee(int idNo, String name, String role, Address address) {
        this.idNo = idNo;
        this.name = name;
        this.role = role;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "idNo=" + idNo +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' + ", city='"+address.getCity()+'\''+", state='"+address.getState()+'\''+
                '}';

    }
}
