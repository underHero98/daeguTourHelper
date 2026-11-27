package com.example.dageutourhelper.api;

import com.example.dageutourhelper.domain.FoodDaegu;
import com.example.dageutourhelper.service.FoodDaeguService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FoodRegiApiTest {

    @Autowired
    FoodRegiApi foodRegiApi;
    @Autowired
    FoodDaeguService foodDaeguService;

    @Test
    void regiFood() throws Exception{
        foodRegiApi.registerFood();
    }

    @Test
    void regiImg() throws Exception{
        List<FoodDaegu> foodDaeguList = foodDaeguService.list();
        foodDaeguList.forEach(t -> {
            FoodDaegu one = foodDaeguService.findOne(t.getId());
            one.setImgUrl(foodDaeguService.findImg("대구 " + t.getName()).get(0));
            foodDaeguService.save(one);
        });
    }
}