package com.example.dageutourhelper.controller;

import com.example.dageutourhelper.api.NaverLoginApiUtil;
import com.example.dageutourhelper.api.NaverProfileApiUtil;
import com.example.dageutourhelper.service.HotelDaeguService;
import com.example.dageutourhelper.service.TourDaeguService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.ResourceBundle;

@Slf4j
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final static ResourceBundle resourceBundle = ResourceBundle.getBundle("Res_keys");
    private final static String NAVER_CLIENT_ID = resourceBundle.getString("naverClientId"); // naver ClientId
    private final static String KAKAO_CLIENT_ID = resourceBundle.getString("kakaoClientId"); // kakao ClientId
    private final static String REDIRECT_BASEURI = resourceBundle.getString("redirectBaseUri");

    //네이버 api
    private final NaverLoginApiUtil naverLoginApiUtil;
    private final NaverProfileApiUtil naverProfileApiUtil;
    private final TourDaeguService tourDaeguService;
    private final HotelDaeguService hotelDaeguService;

    @RequestMapping("/")
    public String home(Model model, HttpSession session) throws IOException{
        log.info("login page");
        /* 네이버 로그인 start */
        // 네이버 콜백 URI 생성
        String naverCallBackUri = URLEncoder.encode(REDIRECT_BASEURI + "/oauth/naver", "utf-8");
        // state 랜덤생성
        SecureRandom naverRandom = new SecureRandom();
        String naverState = new BigInteger(130, naverRandom).toString();
        // 네이버 api url 생성
        String naverApiURL = "https://nid.naver.com/oauth2.0/authorize?response_type=code";
        naverApiURL += String.format("&client_id=%s&redirect_uri=%s&state=%s", NAVER_CLIENT_ID, naverCallBackUri, naverState);

        // 클라이언트 전달
        session.setAttribute("naverState", naverState);
        model.addAttribute("naverLoginUrl", naverApiURL);
        /* 네이버 로그인 end */

        /* 카카오 로그인 start */
        // [ 카카오 로그인
        // 카카오 콜백 URI 생성
        String kakaoCallBackUri = URLEncoder.encode(REDIRECT_BASEURI + "/oauth/kakao", "utf-8");
        // state 랜덤생성
        SecureRandom kakaoRandom = new SecureRandom();
        String kakaoState = new BigInteger(130, kakaoRandom).toString();
        // 카카오 api url 생성
        String kakaoApiURL = "https://kauth.kakao.com/oauth/authorize?response_type=code";
        kakaoApiURL += String.format("&client_id=%s&redirect_uri=%s&state=%s", KAKAO_CLIENT_ID, kakaoCallBackUri, kakaoState);

        // 클라이언트 전달
        session.setAttribute("kakaoState", naverState);
        model.addAttribute("kakaoLoginUrl", kakaoApiURL);
        /* 카카오 로그인 end */

        /* HotelList*/
        model.addAttribute("hotelMainThumb",hotelDaeguService.hotelMainThumb());
        model.addAttribute("hotelThumbList",hotelDaeguService.hotelThumb());

        /* TourList */
        model.addAttribute("tourMainThumb",tourDaeguService.tourMainThumb());
        model.addAttribute("tourThumbList",tourDaeguService.tourThumb());

        return "index";
    }


}
