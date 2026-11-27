package com.example.dageutourhelper.domain.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class HeartDto {

    private Long id;
    private Long memberId;
    private Long boardId;

}
