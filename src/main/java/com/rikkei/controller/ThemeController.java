package com.rikkei.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {

    // API 1: Đổi theme và lưu xuống cookie
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("mode") String mode, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("theme_mode", mode);
        themeCookie.setMaxAge(30 * 24 * 60 * 60);
        themeCookie.setHttpOnly(true);
        themeCookie.setSecure(true);
        themeCookie.setPath("/");
        response.addCookie(themeCookie);

        return "redirect:/";
    }

    // API 2: Trang chủ, đọc theme từ cookie
    @GetMapping("/")
    public String home(@CookieValue(value = "theme_mode", required = false, defaultValue = "light") String theme,
                       Model model) {
        model.addAttribute("theme", theme);
        return "index";
    }
}
