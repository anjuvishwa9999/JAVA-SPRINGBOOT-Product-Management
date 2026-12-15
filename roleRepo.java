package com.example.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Roles;

@Component
public interface roleRepo extends JpaRepository<Roles,Long>{

}
