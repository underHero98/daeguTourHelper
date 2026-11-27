package com.example.dageutourhelper.controller;

import com.example.dageutourhelper.service.FoodDaeguService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@Slf4j
public class FoodController {

    private final FoodDaeguService foodDaeguService;

    @RequestMapping("/foods")
    public String foodDetail(Model model) {
        model.addAttribute("foodList", foodDaeguService.list());
        return "food/food";
    }

}
