package com.example.dageutourhelper.service;

import com.example.dageutourhelper.domain.Member;
import com.example.dageutourhelper.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public Member save(Member member){
        return memberRepository.save(member);
    }

}
