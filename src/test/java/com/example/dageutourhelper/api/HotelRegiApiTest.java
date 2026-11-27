package com.example.dageutourhelper.api;

import com.example.dageutourhelper.domain.FoodDaegu;
import com.example.dageutourhelper.domain.HotelDaegu;
import com.example.dageutourhelper.service.HotelDaeguService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class HotelRegiApiTest {

    @Autowired HotelRegiApi hotelRegiApi;
    @Autowired
    HotelDaeguService hotelDaeguService;

    @Test
    void regi() throws Exception{
        hotelRegiApi.registerHotel();
    }
    @Test
    void regiImg() throws Exception{
        List<HotelDaegu> hotelDaeguList = hotelDaeguService.hotelList();
        hotelDaeguList.forEach(t -> {
            HotelDaegu one = hotelDaeguService.findOne(t.getId());
            one.setImgUrl(hotelDaeguService.findImg("대구 " + t.getName()).get(0));
            hotelDaeguService.save(one);
        });
    }

    @Test
    void imgUrl() throws Exception{
        List<HotelDaegu> hotelDaeguList = hotelDaeguService.hotelList();
        List<String> img = hotelDaeguService.findImg("대구 "+hotelDaeguList.get(39).getName());
        System.out.println(img.toString());
    }
}