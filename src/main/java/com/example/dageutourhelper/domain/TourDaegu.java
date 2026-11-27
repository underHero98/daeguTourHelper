package com.example.dageutourhelper.domain;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
public class TourDaegu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; //관광지
    private String tel; // 전화번호
    private String address; // 주소
    private String region; // 지역
    private String courseTitle; // 코스 주제
    private String courseInfo; // 코스 주제 설명
    private String courseInfoDetail; // 코스설명2
    private String page;  // 홈페이지

    private String imgUrl;
}
