package com.example.LibraryManagement.Service;

import com.example.LibraryManagement.DTOs.Mappers.MemberMapper;
import com.example.LibraryManagement.DTOs.request.MemberRequest;
import com.example.LibraryManagement.DTOs.response.MemberResponse;
import com.example.LibraryManagement.Exceptions.MemberNotFoundException;
import com.example.LibraryManagement.Models.Member;
import com.example.LibraryManagement.Repository.MemberRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {
    @Autowired
    private MemberRepo repo;
    @Autowired
    private MemberMapper mapper;
    public void addMember(@Valid MemberRequest member) {
        Member member1 =mapper.memberRequestToMemberMapper(member);
        repo.save(member1);
    }

    public List<MemberResponse> getAllMembers(Pageable pageable) {
        List<MemberResponse> responses = new ArrayList<>();
        Page<Member> pg= repo.findAll(pageable);
        for(Member member : pg.getContent())
        {
            MemberResponse response=mapper.memberToMemberResponse(member);
            responses.add(response);
        };
        return responses;
    }

    public MemberResponse getMemberById(Integer id) {
        Member member=repo.findById(id).orElseThrow(()-> new MemberNotFoundException("Member not found with id "+ id));
        MemberResponse response= mapper.memberToMemberResponse(member);
        return response;
    }

    public void updateMember(Integer id, @Valid MemberRequest member) {
        Member mem =repo.findById(id).orElseThrow(() -> new MemberNotFoundException("Member not Found to Update by id "+id));
        Member mem1= mapper.updateMemberByMemberRequest(member,mem);
        repo.save(mem1);
    }

    public void deleteMember(Integer id) {
        Member memb = repo.findById(id).orElseThrow(() -> new MemberNotFoundException("Member not Found to Update by id " + id));
        repo.delete(memb);
    }

    public List<MemberResponse> getMembersBySearch(String keyword, Pageable pageable) {
        List<MemberResponse> response= new ArrayList<>();
        Page<Member> pg = repo.findByNameContainingIgnoreCase(keyword,pageable);
        for(Member member : pg.getContent())
        {
            response.add(mapper.memberToMemberResponse(member));
        };
        return response;
    }
    }
