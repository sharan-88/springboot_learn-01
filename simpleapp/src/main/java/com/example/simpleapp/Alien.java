package com.example.simpleapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
public class Alien {

//field injection
    @Autowired
    private Laptop l1 ;

    private Laptop l2;
    private Laptop l3;

    public Alien(Laptop  laptop){
        this.l2 = laptop;
//this autowired is done with in constructor
    }
    @Autowired
    public void setLaptop(Laptop laptop){
        this.l3 = laptop;
    }




//    ------------------------------------------------------------------------------------------------------------------------------

//                  |------------Deskstop
//            computer
//                  |-----------Mobile
    @Autowired
    @Qualifier("deskstop")
    Computer   I1;


    @Autowired
    @Qualifier("mobile")
    Computer  I2 ;
    //------------------------------------------------------------------------------------------------------------------


    public void build(){
        String d1 = l1.compile();
        String d2 =l2.compile();
        String d3 =l3.compile();

        String d4 = I1.compile();
        System.out.println(d1+" field injection");
        System.out.println(d2+" constructor injection");
        System.out.println(d3+" set method  injection");
        System.out.println(d4);
        System.out.println(I2.compile());

        System.out.println("every thing going good ");
    }
}



//        1. one way to create a object and call method
//        2. we  are asking spring since your creating object for dev class we want you to create a obj for Laptop also and\
//           assign to Laptop variable   to do this
//           1 add component to create a object
//           2 one thing is to get the content from the application java and call or
//               @autowired
//            spring search the class by type
// three  ways to do this is
// direct class variables by autowire annotation
// constructor direct passing it as a parameter default it is autowired

// setter method
