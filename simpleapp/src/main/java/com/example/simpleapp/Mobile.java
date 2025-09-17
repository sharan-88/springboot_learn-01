package com.example.simpleapp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Mobile implements Computer{

    public String compile(){
        return "its me mobile how can i compile ";
    }
}
