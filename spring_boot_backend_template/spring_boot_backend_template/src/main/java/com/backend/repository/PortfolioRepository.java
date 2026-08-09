package com.backend.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.entities.Portfolio;
import com.backend.entities.Stock;
import com.backend.entities.User;


@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {


    Optional<Portfolio> findByUserAndStock(User user, Stock stock);


    List<Portfolio> findByUser(User user);


    void deleteByUser(User user);


}