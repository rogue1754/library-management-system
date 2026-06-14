package com.example.LibraryManagement.Repository;

import com.example.LibraryManagement.Models.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookIssueRepo extends JpaRepository<IssueRecord,Integer> {
}
