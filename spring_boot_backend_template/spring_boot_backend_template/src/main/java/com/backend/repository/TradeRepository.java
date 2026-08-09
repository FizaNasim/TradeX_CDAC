package com.backend.repository;


import com.backend.entities.Trade;
import com.backend.entities.User;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface TradeRepository extends JpaRepository<Trade, Long> {


    List<Trade> findByUser(User user);


    void deleteByUser(User user);


}