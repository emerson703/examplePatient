package com.example.demo.controllers;

import com.example.demo.domain.Seller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/v1")
public class sellerController {

    @Autowired
    private Seller seller;

    @GetMapping("/say")
    public String getSeller() {
        seller.showInfo();
        return "Informacion";
    }
}