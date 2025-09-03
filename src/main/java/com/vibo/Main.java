package com.vibo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("bean.xml");
        Student student=(Student)context.getBean("student");
        System.out.println(student.getName());

        Employee emp=(Employee) context.getBean("emp");
        System.out.println(emp.display());

        Scope s1=(Scope) context.getBean("scopeS");
        Scope s2=(Scope) context.getBean("scopeS");
        String s= s1==s2?"same":"diff";
        System.out.println("Singleton objects are "+s);

        Scope p1=(Scope) context.getBean("scopeP");
        Scope p2=(Scope) context.getBean("scopeP");
        String p= p1==p2?"same":"diff";
        System.out.println("Prototype objects are "+p);


        //Person,Desktop,Lsptop,Computer for autowiring ,lazyinit

        //All beans are created except lazy init
        Person person=context.getBean(Person.class); //getBean byType
        person.display();// due to primary desktop object is created
        // but laptop object is not created because of lazy-init="true"
        //object will be create only when it is acessed because of lazy init
        Laptop laptop=context.getBean(Laptop.class);


/*  Output:
        Desktop object created
        Vimal Boopathi D
        Employee{idNo=101, name='Boopathi', role='Java Developer', city='Chennai', state='Tamil Nadu'}
        Singleton objects are same
        Prototype objects are diff
        Code using Desktop
        Laptop object created */

    }
}