package com.example.crud.controller;

import com.example.crud.dto.ApiResponse;
import com.example.crud.dto.request.MemberCreateRequestDto;
import com.example.crud.dto.request.MemberUpdateRequestDto;
import com.example.crud.dto.response.MemberCreateResponseDto;
import com.example.crud.dto.response.MemberDetailResponseDto;
import com.example.crud.dto.response.MemberListResponseDto;
import com.example.crud.dto.response.MemberUpdateResponseDto;
import com.example.crud.service.MemberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {
    // 속성
    private final MemberService memberService;
    private static final Logger log = LoggerFactory.getLogger(MemberController.class);

    // 생성
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // 기능

    /**
     * 회원 생성 API
     * @param memberCreateRequestDto
     * @return
     */
    @PostMapping
    public ResponseEntity<ApiResponse<MemberCreateResponseDto>> createMemberApi(@RequestBody MemberCreateRequestDto memberCreateRequestDto) {

        // 핵심 비지니스 로직
        MemberCreateResponseDto responseDto = memberService.createMember(memberCreateRequestDto);

        // 응답 반환
        ApiResponse<MemberCreateResponseDto> apiResponse = new ApiResponse("created", 201, responseDto);
        ResponseEntity<ApiResponse<MemberCreateResponseDto>> response = new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        return response;

    }

    /**
     * 회원 단건 상세 조회 API
     * @param memberId
     * @return
     */
    @GetMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberDetailResponseDto>> getMemberDetailApi(@PathVariable("memberId") Long memberId) {
        log.info("controller - memberId = {}" , memberId);

        // 핵심 비지니스 로직
        MemberDetailResponseDto responseDto = memberService.getMemberDetail(memberId);

        // 응답 반환
        ApiResponse<MemberDetailResponseDto> apiResponse = new ApiResponse("success", 200, responseDto);
        ResponseEntity<ApiResponse<MemberDetailResponseDto>> response = new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
        return response;
    }

    /**
     * 회원 다건 조회 API
     */
    @GetMapping
    public ResponseEntity<ApiResponse<MemberListResponseDto>> getMemberListApi() {
        log.info("controller - 회원 다건 조회 API");

        // 핵심 비지니스 로직
        MemberListResponseDto responseDto = memberService.getMemberList();

        // 응답 반환
        ApiResponse<MemberListResponseDto> apiListResponse = new ApiResponse("success", 200, responseDto);
        ResponseEntity<ApiResponse<MemberListResponseDto>> response = new ResponseEntity<>(apiListResponse, HttpStatus.CREATED);

        return response;
    }

    /**
     * 회원 수정 API
     */
    @PatchMapping("/{memberId}")
    public ResponseEntity<ApiResponse<MemberUpdateResponseDto>> updateMember(@PathVariable("memberId") Long id, @RequestBody MemberUpdateRequestDto requestDto) {
        log.info("Controller - memberId : {}, memberName : {}", id, requestDto.getName());

        // 핵심 비지니스 로직
        MemberUpdateResponseDto responseDto = memberService.updateMember(id, requestDto);

        // 응답 반환
        ApiResponse<MemberUpdateResponseDto> apiResponse = new ApiResponse<>("updated", HttpStatus.OK.value(), responseDto);
        ResponseEntity<ApiResponse<MemberUpdateResponseDto>> response = new ResponseEntity<>(apiResponse, HttpStatus.OK);

        return response;
    }
}
