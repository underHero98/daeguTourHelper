package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.FoodDaegu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FoodDaeguRepository extends JpaRepository<FoodDaegu,Long> {

    Optional<FoodDaegu> findByName(String name);
}
