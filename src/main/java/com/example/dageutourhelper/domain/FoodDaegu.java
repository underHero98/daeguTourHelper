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
public class FoodDaegu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address; // 주소
    private String category; // ex)한식, 중식, 일식..
    private String name; // 식당 이름
    private String tel; // 식당 전화 번호
    private String pk; // 주차장
    private boolean reserv; // 예약 여부
    private String menu; // 메뉴
    private String open; // 운영시간
    private String note; // 식당 설명

    private String imgUrl;

}
