package com.app.club.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.club.entity.StudentGroup;

public interface StudentGroupRepository extends JpaRepository<StudentGroup, Long> {
}
