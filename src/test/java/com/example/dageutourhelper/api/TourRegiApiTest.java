package com.example.dageutourhelper.api;

import com.example.dageutourhelper.domain.HotelDaegu;
import com.example.dageutourhelper.domain.TourDaegu;
import com.example.dageutourhelper.service.TourDaeguService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TourRegiApiTest {

    @Autowired TourRegiApi tourRegiApi;
    @Autowired
    TourDaeguService tourDaeguService;
    @Test
    void regi() throws Exception{
        tourRegiApi.registerTour();
    }

    @Test
    void regiImg() throws Exception{
        List<TourDaegu> hotelDaeguList = tourDaeguService.tourList();
        hotelDaeguList.forEach(t -> {
            TourDaegu one = tourDaeguService.findOne(t.getId());
            one.setImgUrl(tourDaeguService.findImg("대구 " + t.getName()).get(0));
            tourDaeguService.save(one);
        });
    }
}