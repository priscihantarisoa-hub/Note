package com.note.controller;

import com.note.model.Client;
import com.note.service.ClientServ;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/client")
public class ClientCtrl {
    
    private final ClientServ clientServ;
    
    public ClientCtrl(ClientServ clientServ) {
        this.clientServ = clientServ;
    }
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", clientServ.findAll());
        return "client/client";
    }
    
    @GetMapping("/new")
    public String newClient(Model model) {
        model.addAttribute("client", new Client());
        return "client/form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Client client) {
        clientServ.save(client);
        return "redirect:/client";
    }
    
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        clientServ.findById(id).ifPresent(client -> model.addAttribute("client", client));
        return "client/form";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        clientServ.delete(id);
        return "redirect:/client";
    }
}