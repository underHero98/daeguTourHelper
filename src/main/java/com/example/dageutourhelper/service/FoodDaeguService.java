package com.example.dageutourhelper.service;

import com.example.dageutourhelper.api.ImageSearch;
import com.example.dageutourhelper.domain.FoodDaegu;
import com.example.dageutourhelper.domain.dto.FoodDaeguDto;
import com.example.dageutourhelper.repository.FoodDaeguRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodDaeguService {

    private final FoodDaeguRepository foodDaeguRepository;
    private final ImageSearch imageSearch;

    public void register(FoodDaeguDto foodDto) {

        if (foodDaeguRepository.findByName(foodDto.getName()).isEmpty()){
            entityToDto(foodDaeguRepository.save(dtoToEntity(foodDto)));
        } else {
            System.out.println("ERROR");
        }

    }

    public FoodDaegu dtoToEntity(FoodDaeguDto foodDto) {
        var entity = FoodDaegu.builder()
                .address(foodDto.getAddress())
                .category(foodDto.getCategory())
                .name(foodDto.getName())
                .tel(foodDto.getTel())
                .pk(foodDto.getPk())
                .reserv(foodDto.isReserv())
                .open(foodDto.getOpen())
                .menu(foodDto.getMenu())
                .note(foodDto.getNote())
                .build();
        return entity;
    }

    public FoodDaeguDto entityToDto(FoodDaegu food) {
        var dto = FoodDaeguDto.builder()
                .id(food.getId())
                .address(food.getAddress())
                .category(food.getCategory())
                .name(food.getName())
                .tel(food.getTel())
                .pk(food.getPk())
                .reserv(food.isReserv())
                .open(food.getOpen())
                .menu(food.getMenu())
                .note(food.getNote())
                .build();
        return dto;
    }

    public List<FoodDaegu> list (){
        List<FoodDaegu> list = foodDaeguRepository.findAll();
        return list;
    }
    public List<String> findImg(String foodDaegu){
        return imageSearch.searchImg(foodDaegu);
    }
    public FoodDaegu findOne(Long foodId){
        return foodDaeguRepository.findById(foodId).get();
    }

    public void save(FoodDaegu foodDaegu){
        foodDaeguRepository.save(foodDaegu);
    }

}
