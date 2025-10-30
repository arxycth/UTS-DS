package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class PageController {

    @GetMapping("/hello")
    public String home() {
        return "indexHello"; // Menampilkan templates/index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about"; // Menampilkan templates/about.html
    }

    @GetMapping("/programpersegipanjang")
    public String form() {
        return "formpersegipanjang"; // Menampilkan templates/form.html
    }

    @PostMapping("/submit")
    public String submit(
            @RequestParam("panjang") double panjang,
            @RequestParam("lebar") double lebar,
            Model model
    ) {
        String bentuk = "Persegi Panjang";
        if (panjang == lebar) {
            bentuk = "Bujur Sangkar";
        }

        double keliling = 2 * (panjang + lebar);
        double luas = panjang * lebar;

        model.addAttribute("bentuk", bentuk);
        model.addAttribute("keliling", keliling);
        model.addAttribute("luas", luas);

        return "result"; // Menampilkan templates/result.html
    }
}
