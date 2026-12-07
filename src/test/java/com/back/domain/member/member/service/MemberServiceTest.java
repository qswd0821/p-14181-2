package com.back.domain.member.member.service;

import com.back.domain.member.member.entity.Member;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest
@Transactional
public class MemberServiceTest {
    @Autowired
    private MemberService memberService;

    @Test
    @DisplayName("회원가입 시 apiKey가 발급된다")
    void t1() {
        Member member = memberService.join("usernew", "1234", "유저new");

        assertThat(member.getApiKey()).isNotBlank();
    }

    @Test
    @DisplayName("apiKey로 회원을 찾을 수 있다")
    void t2() {
        Member user1 = memberService.findByUsername("user1").get();

        Member found = memberService.findByApiKey(user1.getApiKey()).get();

        assertThat(found).isEqualTo(user1);
    }
}
