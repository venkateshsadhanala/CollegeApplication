package com.college.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.college.dao.VsmEntity;

@Repository
public interface VsmRepo extends JpaRepository<VsmEntity, Integer>{

}
