package com.example.busbooking.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ViewController{
@GetMapping("/login") public String login(){return "login";}
@GetMapping("/register") public String register(){return "register";}
@GetMapping("/") public String home(){return "dashboard";}
}