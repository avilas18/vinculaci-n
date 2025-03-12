package com.ug.ec.views;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeView {

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("activePage", "home-page");
        model.addAttribute("title", "Home");
        return "layout/layout";
    }

}
