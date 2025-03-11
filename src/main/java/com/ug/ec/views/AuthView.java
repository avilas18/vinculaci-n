package com.ug.ec.views;

import com.ug.ec.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class AuthView {
    @Autowired
    private AuthService authService;

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    @GetMapping("/")
    public String showLoginPage() {
        return "pages/login-page"; // Muestra login.html
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            HttpSession session
    ) {
        try {
            // Llamamos al servicio de autenticación
            Map<String, Object> loginResponse = authService.login(username, password);

            System.out.println(loginResponse);

            if (loginResponse.containsKey("token")) {
                // Guardar el token y usuario en sesión
                session.setAttribute("token", loginResponse.get("token"));
                session.setAttribute("username", loginResponse.get("username"));

                return "redirect:/home"; // Redirigir a la vista protegida
            } else {
                model.addAttribute("error", "Credenciales incorrectas");
                return "pages/login-page";
            }
        } catch (Exception e) {
            logger.info(e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "pages/login-page";
        }
    }
}