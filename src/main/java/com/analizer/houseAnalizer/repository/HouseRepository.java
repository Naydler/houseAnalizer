package com.analizer.houseAnalizer.repository;

import com.analizer.houseAnalizer.entity.House;
import org.springframework.data.jpa.repository.JpaRepository;


public interface HouseRepository extends JpaRepository<House, String> {
    
}