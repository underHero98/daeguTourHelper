package com.example.dageutourhelper.service;

import com.example.dageutourhelper.api.ImageSearch;
import com.example.dageutourhelper.domain.HotelDaegu;
import com.example.dageutourhelper.domain.dto.HotelDaeguDto;
import com.example.dageutourhelper.repository.HotelDaeguRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelDaeguService {


    private final HotelDaeguRepository hotelDaeguRepository;
    private final ImageSearch imageSearch;

    public void register(HotelDaeguDto hotelDaeguDto){
        if (hotelDaeguRepository.findByName(hotelDaeguDto.getName()).isEmpty()){
            entityToDto(hotelDaeguRepository.save(dtoToEntity(hotelDaeguDto)));
        } else {
            System.out.println("ERROR");
        }
    }

    public HotelDaegu dtoToEntity(HotelDaeguDto hotelDto) {
        var entity = HotelDaegu.builder()
                .address(hotelDto.getAddress())
                .name(hotelDto.getName())
                .tel(hotelDto.getTel())
                .service(hotelDto.getService())
                .tag(hotelDto.getTag())
                .facilities(hotelDto.getFacilities())
                .build();
        return entity;
    }

    public HotelDaeguDto entityToDto(HotelDaegu hotel) {
        var dto = HotelDaeguDto.builder()
                .id(hotel.getId())
                .address(hotel.getAddress())
                .name(hotel.getName())
                .tel(hotel.getTel())
                .service(hotel.getService())
                .tag(hotel.getTag())
                .facilities(hotel.getFacilities())
                .build();
        return dto;
    }

    public List<HotelDaegu> hotelList(){
        return hotelDaeguRepository.findAll();
    }


    public HotelDaegu findOne(Long hotelId){
        return hotelDaeguRepository.findById(hotelId).get();

    }
    public void save(HotelDaegu hotelDaegu){
        hotelDaeguRepository.save(hotelDaegu);
    }
    public List<String> findImg(String hotelDaegu){
        return imageSearch.searchImg(hotelDaegu);
    }
    public List<HotelDaegu> hotelThumb(){
        return hotelDaeguRepository.findHotelThumb();
    }

    public List<HotelDaegu> hotelMainThumb(){
        return hotelDaeguRepository.hotelMainThumb();
    }
}
