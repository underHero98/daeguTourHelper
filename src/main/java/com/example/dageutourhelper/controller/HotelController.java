package com.example.dageutourhelper.controller;

import com.example.dageutourhelper.service.HotelDaeguService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@Slf4j
public class HotelController {

    private final HotelDaeguService hotelDaeguService;

    @RequestMapping("/hotels")
    public String hotel(Model model){
        /* hotel list */
        model.addAttribute("hotelList",hotelDaeguService.hotelList());
        log.info("access hotel page");
        return "hotel/hotel";
    }
}
