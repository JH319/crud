package com.example.crud.dto.response;

public class MemberCreateResponseDto {

    private Long id;

    public MemberCreateResponseDto(Long memberId) {
        this.id = memberId;
    }

    public Long getId() {
        return id;
    }
}
