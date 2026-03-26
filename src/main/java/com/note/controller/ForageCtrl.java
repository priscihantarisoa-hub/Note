package com.note.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ForageCtrl {

    @GetMapping("/forage")
    public String index(Model model) {
        model.addAttribute("activePage", "forage");
        return "forage/index";
    }
}