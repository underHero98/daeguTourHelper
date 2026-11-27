package com.example.dageutourhelper.api;

import com.example.dageutourhelper.domain.dto.TourDaeguDto;
import com.example.dageutourhelper.service.TourDaeguService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class TourRegiApi {

    private final TourDaeguService tourDaeguService;
    private final RestTemplate restTemplate = new RestTemplate();

    public void test() throws IOException {
        URI uri = UriComponentsBuilder
                .fromUriString("https://api.odcloud.kr/api/15087234/v1/uddi:927f8b4b-0241-4461-9924-f8dfffbe5394?")
                .queryParam("page", "1")
                .queryParam("perPage", "10")
                .queryParam("serviceKey", System.getenv("TOUR_API_KEY"))
                .encode().build().toUri();

        restTemplate.getInterceptors().add((request, body, execution) -> {
            ClientHttpResponse response = execution.execute(request, body);
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            return response;
        });
//
        final HttpHeaders headers = new HttpHeaders();
        final HttpEntity<?> entity = new HttpEntity<>(headers);
        var returnData = restTemplate.exchange(
                uri,
                HttpMethod.GET,
                entity,
                new ParameterizedTypeReference<Map<String, Object>>() {
                }
        ).getBody();
//
//        System.out.println("returnData = " + returnData);
    }

    public void registerTour() throws IOException {
        StringBuilder urlBuilder = new StringBuilder("https://api.odcloud.kr/api/15087234/v1/uddi:927f8b4b-0241-4461-9924-f8dfffbe5394"); /*URL*/
        urlBuilder.append("?" + URLEncoder.encode("page", "UTF-8") + "=" + URLEncoder.encode("0", "UTF-8")); /*페이지번호*/
        urlBuilder.append("&" + URLEncoder.encode("perPage", "UTF-8") + "=" + URLEncoder.encode("0", "UTF-8")); /*한 페이지 결과 수*/
        urlBuilder.append("&serviceKey=").append(URLEncoder.encode(System.getenv("TOUR_API_KEY"), "UTF-8"));
        URL url = new URL(urlBuilder.toString());

        /* start */
        URI uri = null;
        try {
            uri = url.toURI();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        restTemplate.getInterceptors().add((request, body, execution) -> {
            ClientHttpResponse response = execution.execute(request, body);
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            return response;
        });

        final HttpHeaders headers = new HttpHeaders();
        final HttpEntity<?> entity = new HttpEntity<>(headers);
        var returnData = restTemplate.exchange(
                uri,
                HttpMethod.GET,
                entity,
                new ParameterizedTypeReference<Map<String, Object>>() {
                }
        ).getBody();

        ArrayList<Object> dataList = (ArrayList<Object>) returnData.get("data");
        System.out.println("dataList = " + dataList);
        dataList.forEach(e -> {
            Map<String, String> dataMap = (Map<String, String>) e;
            Map<String, Object> entityMap = new HashMap<>();
            String key;
            String value;

            for (Map.Entry<String, String> entry : dataMap.entrySet()) {
                switch (entry.getKey()) {
                    case "관광지":
                        key = "name";
                        break;
                    case "전화번호":
                        key = "tel";
                        break;
                    case "주소":
                        key = "address";
                        break;
                    case "지역":
                        key = "region";
                        break;
                    case "코스 주제":
                        key = "courseTitle";
                        break;
                    case "코스 주제 설명":
                        key = "courseInfo";
                        break;
                    case "코스설명2":
                        key = "courseInfoDetail";
                        break;
                    case "홈페이지":
                        key = "page";
                        break;
                    default:
                        continue;
                }

                value = entry.getValue();


                if (value != null && value.length() >= 255) {
                    entityMap.put(key, value.substring(0, 254));
                } else if (value != null) {
                    entityMap.put(key, value);
                }

            }

            TourDaeguDto tourDaeguDto = new ObjectMapper().convertValue(entityMap, TourDaeguDto.class);
            tourDaeguService.register(tourDaeguDto);
        });

        /* end */

    }

}
