package com.example.LibraryManagement.Controller;
import com.example.LibraryManagement.DTOs.request.MemberRequest;
import com.example.LibraryManagement.DTOs.response.MemberResponse;
import com.example.LibraryManagement.Service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MemberController {
    @Autowired
    MemberService service;
    @GetMapping("/members")
    public ResponseEntity<List<MemberResponse>> getMembers(@RequestParam int pgno, @RequestParam int pgsize)
    {
        List<MemberResponse> members=service.getAllMembers(PageRequest.of(pgno,pgsize));
        return ResponseEntity.ok(members);
    }
    @GetMapping("/member/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Integer id)
    {
        return ResponseEntity.ok(service.getMemberById(id));
    }
    @PostMapping("/member")
    public ResponseEntity<String> putMember(@Valid @RequestBody MemberRequest request)
    {
        service.addMember(request);
        return ResponseEntity.ok().body("Member added Successfully");
    }
    @PutMapping("/member/{id}")
    public ResponseEntity<String> updateMember(@Valid @RequestBody MemberRequest request, @PathVariable Integer id)
    {
        service.updateMember(id,request);
        return ResponseEntity.ok().body("Member Updated Successfully");
    }
    @DeleteMapping("/member/{id}")
    public ResponseEntity<String> deleteMember(@PathVariable Integer id)
    {
        service.deleteMember(id);
        return ResponseEntity.ok().body("Member Deleted Successfully");
    }
    @GetMapping("/member/search")
    public ResponseEntity<List<MemberResponse>> searchingMember(@RequestParam String keyword, @RequestParam int pgno, @RequestParam int pgsize)
    {
        List<MemberResponse> response=service.getMembersBySearch(keyword, PageRequest.of(pgno, pgsize));
        return ResponseEntity.ok().body(response);

    }
}
