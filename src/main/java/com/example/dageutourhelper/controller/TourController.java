package com.example.dageutourhelper.controller;


import com.example.dageutourhelper.service.TourDaeguService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@Slf4j
public class TourController {

    private final TourDaeguService tourDaeguService;

    @RequestMapping("/tours")
    public String hotel(Model model){
        /* tour list */
        model.addAttribute("tourList",tourDaeguService.tourList());
        log.info("access tour page");
        return "tour/tour";
    }
}
