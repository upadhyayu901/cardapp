package com.neurocom.cardapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String home() {
        return "add"; // default page
    }

    @GetMapping("/searchpage")
    public String searchPage() {
        return "search";
    }
}
