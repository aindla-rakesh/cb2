package com.cib.cb2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CircuteController {

    @GetMapping("/two")
    public String welcome(){
     return "welcome to service two";
    }


}
