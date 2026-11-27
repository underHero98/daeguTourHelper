package com.example.dageutourhelper.repository;

import com.example.dageutourhelper.domain.TourDaegu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TourDaeguRepository extends JpaRepository<TourDaegu,Long> {
    Optional<TourDaegu> findByName(String name);

    @Query(value = "select t from TourDaegu t where t.id <=6")
    List<TourDaegu> findTourThumb();

    @Query(value = "select t from TourDaegu t where t.id =7")
    List<TourDaegu> tourMainThumb();
}
