package com.contentapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contentapp.Entity.Membership;
import com.contentapp.repo.MembershipRepository;

@Service
public class MembershipService {

    @Autowired
    private MembershipRepository membershipRepository;


    public Membership createMembership(Membership membership) {
        return membershipRepository.save(membership);
    }

    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }

    public Membership getMembershipById(Long id) {
        return membershipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Membership not found"));
    }

    public Membership updateMembership(Long id, Membership updatedMembership) {

        Membership existing = getMembershipById(id);

        existing.setName(updatedMembership.getName());
        existing.setLevel(updatedMembership.getLevel());
        existing.setPrice(updatedMembership.getPrice());
        existing.setDurationDays(updatedMembership.getDurationDays());
        existing.setDescription(updatedMembership.getDescription());
        existing.setActive(updatedMembership.getActive());

        return membershipRepository.save(existing);
    }

    public void deleteMembership(Long id) {
        membershipRepository.deleteById(id);
    }
}