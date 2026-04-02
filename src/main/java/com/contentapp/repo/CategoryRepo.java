package com.contentapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.contentapp.Entity.Category;



@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {

}
