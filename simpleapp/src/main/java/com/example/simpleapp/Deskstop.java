package com.example.simpleapp;

import org.springframework.stereotype.Component;

@Component
public class Deskstop implements Computer {

    public String   compile(){
        return "compiling the your own computer 404  from Deskstop";
    }
}
