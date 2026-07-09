package net.javaguides.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * -------------------------------------------------------
 * Project     : WorkSync Portal
 * Controller  : Main Controller
 * Description : Handles application home and login pages.
 * -------------------------------------------------------
 */
@Controller
public class MainController {

    /**
     * Displays the login page.
     *
     * @return login page
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /**
     * Redirects the root URL to the login page.
     * Uncomment this if you want the application to open the login page
     * when visiting http://localhost:8080
     */
    /*
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }
    */

}