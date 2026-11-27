package com.example.dageutourhelper.controller;

import com.example.dageutourhelper.api.KakaoLoginApiUtil;
import com.example.dageutourhelper.api.KakaoProfileApiUtil;
import com.example.dageutourhelper.api.NaverLoginApiUtil;
import com.example.dageutourhelper.api.NaverProfileApiUtil;
import com.example.dageutourhelper.domain.Member;
import com.example.dageutourhelper.domain.dto.MemberDto;
import com.example.dageutourhelper.repository.MemberRepository;
import com.example.dageutourhelper.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.json.ParseException;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

@Slf4j
@Controller
@RequiredArgsConstructor
public class LoginController {
    private final static ResourceBundle resourceBundle = ResourceBundle.getBundle("Res_keys");
    private final static String NAVER_CLIENT_ID = resourceBundle.getString("naverClientId"); // naver ClientId
    private final static String KAKAO_CLIENT_ID = resourceBundle.getString("kakaoClientId"); // kakao ClientId
    private final static String REDIRECT_BASEURI = resourceBundle.getString("redirectBaseUri");

    //네이버 api
    private final NaverLoginApiUtil naverLoginApiUtil;
    private final NaverProfileApiUtil naverProfileApiUtil;

    //카카오 api
    private final KakaoLoginApiUtil kakaoLoginApiUtil;
    private final KakaoProfileApiUtil kakaoProfileApiUtil;
    private final MemberService memberService;
    private final MemberRepository memberRepository;


    // Login post ajax
    @PostMapping("/memberLogin")
    public @ResponseBody String test(@RequestBody @Validated Member member,
                                     HttpServletResponse response,
                                     HttpSession session) throws Exception {

        try {
            Optional<Member> members = memberRepository.findByNameAndPw(member.getName(), member.getPw());
            if (members.isEmpty()) {
                log.info("[login fail!!] >>>>> id = {}, pw = {}", member.getName(), member.getPw());
                return "0";
            } else {
                members.ifPresent(e -> {
                    log.info("[Login Name] = {}", members.get().getName());
                    session.setAttribute("memberInfo", members.get());
                });
                return "login success";

            }
        } catch (Exception e) {
            return e.getMessage();
        }

    }

    // sign-up ajax post
    @PostMapping("/memberRegister")
    public @ResponseBody String loginTest(@RequestBody @Validated MemberDto memberDto,
                                          HttpSession session) {
        try {
            Optional<Member> dupName = memberRepository.findByName(memberDto.getName());
            if (!memberDto.getPw().equals(memberDto.getPw2()) || memberDto.getPw().equals("") || memberDto.getPw2().equals("")) {
                log.info("[login fail!! not!! pw.equals(pw2)] >>>> id = {}, pw = {}, pw2 = {}", memberDto.getName(), memberDto.getPw(), memberDto.getPw());
                return "0";
            } else if (dupName.isPresent()) {
                if (memberDto.getName().equals(dupName.get().getName())) {
                    log.info("[login fail!! duplicated name] >>>> id = {}, pw = {}, pw2 = {}", memberDto.getName(), memberDto.getPw(), memberDto.getPw());
                    return "1";
                }
            } else {
                Member memberInfo = Member.builder()
                        .name(memberDto.getName())
                        .pw(memberDto.getPw())
                        .createAt(LocalDateTime.now())
                        .build();
                session.setAttribute("memberInfo", memberInfo);
                memberService.save(memberInfo);
                log.info("[login success!!!] >>>> name = {}", memberInfo.getName());
                return "9";
            }

        } catch (Exception e) {
            return e.getMessage();
        }
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        log.info("logout");
        session.invalidate();
        return "redirect:/";
    }

    /* 네이버 로그인 start */
    @RequestMapping("/oauth/naver")
    public String naverOauth(HttpSession session, HttpServletRequest request)
            throws UnsupportedEncodingException, ParseException {

        //네이버 토큰 발급
        Map<String, String> res = naverLoginApiUtil.getTokens(request);
        String access_token = res.get("access_token");
        String refresh_token = res.get("refresh_token");

        session.setAttribute("naverCurrentAT", access_token);
        session.setAttribute("naverCurrentRT", refresh_token);

        /* access token을 사용해 사용자 프로필 조회 api 호출 */
        Map<String, String> profile = naverProfileApiUtil.getProfile(access_token); // Map으로 사용자 데이터 받기

        //회원가입 조회
        String pw = profile.get("id");
        String email = profile.get("email");

        return apiUserLogin(email, pw, session);
    }

    /* 카카오 로그인 start */
    @RequestMapping("/oauth/kakao")
    public String kakaoOauth(HttpSession session, HttpServletRequest request)
            throws UnsupportedEncodingException, ParseException {

        //카카오 토큰 발급
        Map<String, String> res = kakaoLoginApiUtil.getTokens(request);
        String access_token = res.get("access_token");
        String refresh_token = res.get("refresh_token");

        session.setAttribute("kakaoCurrentAT", access_token);
        session.setAttribute("kakaoCurrentRT", refresh_token);

        /* access token을 사용해 사용자 프로필 조회 api 호출 */
        Map<String, String> profile = kakaoProfileApiUtil.getProfile(access_token); // Map으로 사용자 데이터 받기

        //회원가입 조회
        String identifier = profile.get("id");
        String email = profile.get("email");

        return apiUserLogin(email, identifier, session);
    }

//    카카오, 네이버 API로 로그인 하는 경우
    public String apiUserLogin(String name, String pw, HttpSession session) {

        boolean isExistUser = memberRepository.findByNameAndPw(name, pw).isPresent();

        //신규 회원 등록
        if (isExistUser == false) {

            var member = Member.builder()
                    .name(name)
                    .pw(pw)
                    .createAt(LocalDateTime.now())
                    .build();
            memberService.save(member);
        }

        var memberInfo = memberRepository.findByNameAndPw(name, pw).get();
        session.setAttribute("memberInfo", memberInfo);

        //기존 회원 닉네임 유무 판별
        if (memberInfo.getName() == null) {
            return "redirect:/";
        } else {
            return "redirect:/";
        }
    }

}
