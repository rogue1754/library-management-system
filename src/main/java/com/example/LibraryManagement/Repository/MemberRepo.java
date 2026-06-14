package com.example.LibraryManagement.Repository;

import com.example.LibraryManagement.Models.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MemberRepo extends JpaRepository<Member,Integer> {
    Page<Member> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
}
