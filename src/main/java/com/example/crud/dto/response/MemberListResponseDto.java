package com.example.crud.dto.response;

import java.util.List;

public class MemberListResponseDto {

    // 속성
    private Integer count;
    private List<MemberListResponseDto.MemberDto> memberList;

    // 생성자
    public MemberListResponseDto(Integer count, List<MemberListResponseDto.MemberDto> memberList) {
        this.count = count;
        this.memberList = memberList;
    }

    // 기능
    /**
     * 스프링이 response json 만들 때 사용하는 getter 입니다.
     * @return
     */
    public Integer getCount() {
        return count;
    }

    public List<MemberListResponseDto.MemberDto> getMemberList() {
        return memberList;
    }


    /**
     * 내부클래스 (= 중첩 클래스)
     * static을 꼭 붙여줘야 함
     */
    public static class MemberDto {
        // 속성
        private Long id;
        private String name;

        // 생성자
        public MemberDto(Long memberId, String name) {
            this.id = memberId;
            this.name = name;
        }

        // 기능
        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

    }
}
