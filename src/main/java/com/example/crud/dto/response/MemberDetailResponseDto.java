package com.example.crud.dto.response;

public class MemberDetailResponseDto {

    // 속성
    private Long id;
    private String name;


    // 생성자
    public MemberDetailResponseDto(Long memberId, String name) {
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
