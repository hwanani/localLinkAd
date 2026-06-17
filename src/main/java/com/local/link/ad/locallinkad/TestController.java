package com.local.link.ad.locallinkad;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {


    @GetMapping
    public String hello() {
        return "로컬링크애드";
    }

}
