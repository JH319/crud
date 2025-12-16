package com.example.crud.service;

import com.example.crud.dto.request.MemberCreateRequestDto;
import com.example.crud.dto.request.MemberUpdateRequestDto;
import com.example.crud.dto.response.MemberCreateResponseDto;
import com.example.crud.dto.response.MemberDetailResponseDto;
import com.example.crud.dto.response.MemberListResponseDto;
import com.example.crud.dto.response.MemberUpdateResponseDto;
import com.example.crud.entity.Member;
import com.example.crud.repository.MemberRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service

public class MemberService {
    // 속성
    private final MemberRepository memberRepository;
    private static final Logger log = LoggerFactory.getLogger(MemberService.class);

    // 생성자
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // 기능

    /**
     * 회원 생성 로직
     * @param memberCreateRequestDto
     * @return
     */
    @Transactional
    public MemberCreateResponseDto createMember(MemberCreateRequestDto memberCreateRequestDto) {
        // 1. 데이터 준비
        String name = memberCreateRequestDto.getName();

        // 2. 회원 엔티티 생성
        Member newMember = new Member(name);

        // 3. 저장 - 레포지토리 활용
        Member savedMenber = memberRepository.save(newMember);
        Long foundId = savedMenber.getId();

        // 4. Dto 생성
        MemberCreateResponseDto responseDto = new MemberCreateResponseDto(foundId);
        return responseDto;
    }

    /**
     * 회원 상세 정보 조회 로직
     * @param memberId
     */
    @Transactional(readOnly = true)
    public MemberDetailResponseDto getMemberDetail(Long memberId) {
        log.info("service - memberId = {}", memberId);

        // 회원 상세 조회
        Member foundMember = memberRepository.findById(memberId)
                .orElseThrow(()-> new RuntimeException("멤버가 존재하지 않습니다."));

        // dto 만들기
        Long foundMemberId = foundMember.getId();
        String foundMemberName = foundMember.getName();

        MemberDetailResponseDto response = new MemberDetailResponseDto(foundMemberId, foundMemberName);
        return response;
    }

    /**
     * 회원 다건 조회 로직
     */
    @Transactional(readOnly = true)
    public MemberListResponseDto getMemberList() {

        // 데이터 조회
        List<Member> memberList = memberRepository.findByIsDeletedFalse();
        int count = memberList.size();

        // 내부 dto 만들기
        List<MemberListResponseDto.MemberDto> memberDtoList = new ArrayList<>();

        for (Member member : memberList) {

            Long foundMemberId = member.getId();
            String foundMemberName = member.getName();

            MemberListResponseDto.MemberDto response= new MemberListResponseDto.MemberDto(foundMemberId, foundMemberName);
            memberDtoList.add(response);
        }

        // 외부 dto 만들기 (data에 count, memberList 넣기)
        MemberListResponseDto memberListResponseDto = new MemberListResponseDto(count, memberDtoList);
        return memberListResponseDto;
    }

    /**
     * 회원 수정 로직
     */
    @Transactional
    public MemberUpdateResponseDto updateMember(Long memberId, MemberUpdateRequestDto requestDto) {

        // 회원 조회
        Member foundMember = memberRepository.findByIdAndIsDeletedFalse((memberId))
                .orElseThrow(()-> new RuntimeException("멤버가 존재하지 않습니다."));

        // 회원 수정
        String newMemberName = requestDto.getName();
        Member updatedMember = foundMember.update(newMemberName);

        // dto 만들기
        MemberUpdateResponseDto updateResponseDto = new MemberUpdateResponseDto(updatedMember.getId());

        return updateResponseDto;


    }
}
