package com.example.LibraryManagement.DTOs.Mappers;

import com.example.LibraryManagement.DTOs.request.MemberRequest;
import com.example.LibraryManagement.DTOs.response.MemberResponse;
import com.example.LibraryManagement.Models.Member;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    Member memberRequestToMemberMapper(MemberRequest request);
    MemberResponse memberToMemberResponse(Member member);
    Member updateMemberByMemberRequest(MemberRequest request, @MappingTarget Member member);
}
