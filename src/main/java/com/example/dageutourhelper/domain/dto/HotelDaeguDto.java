package com.example.dageutourhelper.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class HotelDaeguDto {

    private Long id;

    private String address;    // 주소
    private String name;    // 숙소이름
    private String tel;     // 숙소전화번호
    private String service;     // 서비스
    private String tag;         // 호텔 태그
    private String facilities;     // 시설

    private String imgUrl;
}
