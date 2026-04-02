package com.contentapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.contentapp.Entity.User;
import com.contentapp.Entity.UserMembership;
import com.contentapp.repo.UserRepo;
import com.contentapp.service.UserMembershipService;

@RestController
@RequestMapping("/user-membership")
public class UserMembershipController {

	private static final Logger log = LoggerFactory.getLogger(UserMembershipController.class);

	@Autowired
	private UserMembershipService userMembershipService;

	@Autowired
	private UserRepo userRepo;
	
	@GetMapping("/my")
	public ResponseEntity<UserMembership> getMyMembership(
	        @AuthenticationPrincipal UserDetails userDetails) {
	    
	    log.info("Inside fetch my membership for UserDetails: " + userDetails);

	    String username = userDetails.getUsername();

	    // fetch user from DB
	    User user = userRepo.findByUsername(username)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    return ResponseEntity.ok(userMembershipService.getByUser(user));
	}

	@PostMapping("/create")
	public ResponseEntity<UserMembership> createMembership(@RequestParam Long userId, @RequestParam Long membershipId) {
		  log.info("Inside create user membership for user id: " + userId+" with memebership id "+membershipId);

		UserMembership membership = userMembershipService.createUserMembership(userId, membershipId);

		return ResponseEntity.ok(membership);
	}
	
	@GetMapping("/all")
	 @PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<UserMembership>> getAllUserMemberships() {
		List<UserMembership> list =userMembershipService.getAllUserMemberships();
		return ResponseEntity.ok(list);
		
	}
	
}