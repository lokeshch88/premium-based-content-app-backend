package com.contentapp.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contentapp.Entity.GeneralParameter;

public interface GeneralParameterRepo extends JpaRepository<GeneralParameter, Long> {

	GeneralParameter findByParameter(String parameter);

}
