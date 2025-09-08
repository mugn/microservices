package com.example.demo.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/apiGateway")
public class ApiGatewayController {

    @GetMapping("/fromApiGateway")
    public String printConfigServerUrl() {
        return "fromapiGateway WE ARE ROUTING";
    }

}
