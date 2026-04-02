package com.contentapp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.contentapp.Entity.Membership;
import com.contentapp.Entity.User;
import com.contentapp.Entity.UserMembership;
import com.contentapp.repo.MembershipRepository;
import com.contentapp.repo.UserMembershipRepository;
import com.contentapp.repo.UserRepo;

@Service
public class UserMembershipService {

    @Autowired
    private UserMembershipRepository userMembershipRepository;
    

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private MembershipRepository membershipRepository;

    public UserMembership getUserMembership(Long userId) {

        return userMembershipRepository
                .findByUserIdAndActiveTrue(userId);
    }
    

    //first craete service not works fro existing memebreship upgarade
//    public UserMembership createUserMembership(Long userId, Long membershipId) {
//
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Membership membership = membershipRepository.findById(membershipId)
//                .orElseThrow(() -> new RuntimeException("Membership not found"));
//        
//        UserMembership existingActiveUserMembership=userMembershipRepository.findByUserIdAndActiveTrue(userId);
//        
//        //if existing user membership found update it with newer one
//        
//
//        
//        UserMembership userMembership = new UserMembership();
//
//        userMembership.setUser(user);
//        userMembership.setMembership(membership);
//
//        LocalDateTime startDate = LocalDateTime.now();
//        LocalDateTime expiryDate = startDate.plusDays(membership.getDurationDays());
//
//        userMembership.setStartDate(startDate);
//        userMembership.setExpiryDate(expiryDate);
//        userMembership.setActive(true);
//
//        return userMembershipRepository.save(userMembership);
//    }
    public UserMembership createUserMembership(Long userId, Long membershipId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Membership newMembership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new RuntimeException("Membership not found"));

        // Check if existing membership
        Optional<UserMembership> existingOpt =
                userMembershipRepository.findByUserId(userId);

        if (existingOpt.isPresent()) {

            UserMembership existing = existingOpt.get();

            //Prevent downgrade or same plan
            if (existing.getMembership().getLevel() >= newMembership.getLevel()) {
                throw new RuntimeException("You already have same or higher membership");
            }

            // Upgrade membrship logic
            existing.setMembership(newMembership);

            LocalDateTime startDate = LocalDateTime.now();
            LocalDateTime expiryDate = startDate.plusDays(newMembership.getDurationDays());

            existing.setStartDate(startDate);
            existing.setExpiryDate(expiryDate);
            existing.setActive(true);

            return userMembershipRepository.save(existing);
        }

        // New membership -first
        UserMembership userMembership = new UserMembership();

        userMembership.setUser(user);
        userMembership.setMembership(newMembership);

        LocalDateTime startDate = LocalDateTime.now();
        LocalDateTime expiryDate = startDate.plusDays(newMembership.getDurationDays());

        userMembership.setStartDate(startDate);
        userMembership.setExpiryDate(expiryDate);
        userMembership.setActive(true);

        return userMembershipRepository.save(userMembership);
    }


    public UserMembership getByUser(User user) {

        return userMembershipRepository
                .findByUser(user)
                .orElseThrow(() -> new RuntimeException("Membership not found for user"));
    }


	public List<UserMembership> getAllUserMemberships() {
		
		return userMembershipRepository.findAll();
	}
}