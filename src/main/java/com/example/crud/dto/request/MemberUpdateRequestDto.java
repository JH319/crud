package com.example.crud.dto.request;

public class MemberUpdateRequestDto {

    // 속성
    private String name;

    // 생성자
    public MemberUpdateRequestDto(String name) {
        this.name = name;
    }

    // 기능
    public String getName() {
        return name;
    }
}
