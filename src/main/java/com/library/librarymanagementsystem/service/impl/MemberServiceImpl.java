package com.library.librarymanagementsystem.service.impl;

import com.library.librarymanagementsystem.dto.request.MemberRequest;
import com.library.librarymanagementsystem.dto.response.MemberResponse;
import com.library.librarymanagementsystem.entity.Member;
import com.library.librarymanagementsystem.exception.DuplicateResourceException;
import com.library.librarymanagementsystem.exception.ResourceNotFoundException;
import com.library.librarymanagementsystem.mapper.MemberMapper;
import com.library.librarymanagementsystem.repository.MemberRepository;
import com.library.librarymanagementsystem.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;


    @Override
    public MemberResponse create(MemberRequest request) {

        if (memberRepository.existsByEmailAndDeletedAtIsNull(request.email())) {

            throw new DuplicateResourceException(
                    "Member with email "
                            + request.email()
                            + " already exists"
            );
        }


        Member member = Member.builder()
                .name(request.name())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .address(request.address())
                .build();


        Member savedMember = memberRepository.save(member);

        return memberMapper.toResponse(savedMember);
    }


    @Override
    public List<MemberResponse> findAll() {

        return memberRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(memberMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public MemberResponse findById(Long id) {

        Member member = getMember(id);

        return memberMapper.toResponse(member);
    }


    @Override
    public MemberResponse update(Long id, MemberRequest request) {

        Member member = getMember(id);


        if (!member.getEmail().equals(request.email())
                && memberRepository.existsByEmailAndDeletedAtIsNull(request.email())) {

            throw new DuplicateResourceException(
                    "Member with email "
                            + request.email()
                            + " already exists"
            );
        }


        member.setName(request.name());
        member.setEmail(request.email());
        member.setPhoneNumber(request.phoneNumber());
        member.setAddress(request.address());


        Member updatedMember = memberRepository.save(member);

        return memberMapper.toResponse(updatedMember);
    }


    @Override
    public void delete(Long id) {

        Member member = getMember(id);

        member.setDeletedAt(LocalDateTime.now());

        memberRepository.save(member);
    }


    private Member getMember(Long id) {

        return memberRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Member not found with id: " + id
                        )
                );
    }
}