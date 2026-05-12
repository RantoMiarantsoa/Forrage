package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String redirectToHome() {
        return "redirect:/demandes/list";
    }

    @GetMapping("/index.jsp")
    public String redirectFromIndex() {
        return "redirect:/demandes/list";
    }
}
