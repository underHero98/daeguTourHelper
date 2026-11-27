package com.example.dageutourhelper.service;


import com.example.dageutourhelper.api.ImageSearch;
import com.example.dageutourhelper.domain.TourDaegu;
import com.example.dageutourhelper.domain.dto.TourDaeguDto;
import com.example.dageutourhelper.repository.TourDaeguRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TourDaeguService {

    private final TourDaeguRepository tourDaeguRepository;
    private final ImageSearch imageSearch;

    public void register(TourDaeguDto tourDaeguDto){
        if (tourDaeguRepository.findByName(tourDaeguDto.getName()).isEmpty()){
            entityToDto(tourDaeguRepository.save(dtoToEntity(tourDaeguDto)));
        } else {
            System.out.println("ERROR");
        }
    }

    public TourDaegu dtoToEntity(TourDaeguDto tourDaeguDto) {
        var entity = TourDaegu.builder()
                .name(tourDaeguDto.getName())
                .tel(tourDaeguDto.getTel())
                .address(tourDaeguDto.getAddress())
                .region(tourDaeguDto.getRegion())
                .courseTitle(tourDaeguDto.getCourseTitle())
                .courseInfo(tourDaeguDto.getCourseInfo())
                .courseInfoDetail(tourDaeguDto.getCourseInfoDetail())
                .page(tourDaeguDto.getPage())
                .build();
        return entity;
    }

    public TourDaeguDto entityToDto(TourDaegu tour) {
        var dto = TourDaeguDto.builder()
                .id(tour.getId())
                .name(tour.getName())
                .tel(tour.getTel())
                .address(tour.getAddress())
                .region(tour.getRegion())
                .courseTitle(tour.getCourseTitle())
                .courseInfo(tour.getCourseInfo())
                .courseInfoDetail(tour.getCourseInfoDetail())
                .page(tour.getPage())
                .build();
        return dto;
    }

    public List<TourDaegu> tourList(){
        return tourDaeguRepository.findAll();
    }

    public TourDaegu findOne(Long tourId){
        return tourDaeguRepository.findById(tourId).get();
    }

    public void save(TourDaegu hotelDaegu){
        tourDaeguRepository.save(hotelDaegu);
    }
    public List<String> findImg(String tourDaegu){
        return imageSearch.searchImg(tourDaegu);
    }
    public List<TourDaegu> tourThumb(){
        return tourDaeguRepository.findTourThumb();
    }

    public List<TourDaegu> tourMainThumb(){
        return tourDaeguRepository.tourMainThumb();
    }
}
