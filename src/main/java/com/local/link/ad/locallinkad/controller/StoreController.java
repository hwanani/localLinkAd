package com.local.link.ad.locallinkad.controller;


import com.local.link.ad.locallinkad.service.StoreService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping("/")
    public String hello() {
        return storeService.hello();
    }

}