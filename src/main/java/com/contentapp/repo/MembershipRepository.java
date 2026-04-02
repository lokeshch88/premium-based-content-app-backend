package com.contentapp.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import com.contentapp.Entity.Membership;

public interface MembershipRepository extends JpaRepository<Membership, Long> {

    Membership findByName(String name);

}