package com.samuel.myfirstspringbootproject;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @RequestMapping()

    public String greet (){

        return "hello world, this is my first spring boot project";
    }
}
