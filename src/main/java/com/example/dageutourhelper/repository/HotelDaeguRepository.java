package com.example.dageutourhelper.repository;


import com.example.dageutourhelper.domain.HotelDaegu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelDaeguRepository extends JpaRepository<HotelDaegu, Long> {

    Optional<HotelDaegu> findByName(String name);

    @Query(value = "select h from HotelDaegu h where h.id <=6")
    List<HotelDaegu> findHotelThumb();

    @Query(value = "select h from HotelDaegu h where h.id =7")
    List<HotelDaegu> hotelMainThumb();

}
