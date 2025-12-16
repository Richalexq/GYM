package com.gym.gym.repository;

import com.gym.gym.model.AffiliatedModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository 
public interface AffiliatedRepository extends JpaRepository<AffiliatedModel, Integer> {
}