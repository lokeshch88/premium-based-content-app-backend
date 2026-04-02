package com.contentapp.repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contentapp.Entity.User;
import com.contentapp.Entity.UserMembership;

public interface UserMembershipRepository extends JpaRepository<UserMembership, Long> {

    UserMembership findByUserIdAndActiveTrue(Long userId);

	Optional<UserMembership> findByUser(User user);

	Optional<UserMembership> findByUserId(Long userId);

}