package se.iths.erikthorell.geminilabb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import se.iths.erikthorell.geminilabb.service.GeminiService;

@Controller
public class GeminiController {
    private final GeminiService geminiService;
    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt, Model model){
        String answer = geminiService.ask(prompt);
        model.addAttribute("answer", answer);
        model.addAttribute("chats", geminiService.getAllChats());
        return "ask";
    }

    @GetMapping("/")
    public String showAskPage(Model model){
        model.addAttribute("chats", geminiService.getAllChats());
        return "ask";
    }
}
