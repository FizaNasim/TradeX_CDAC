package com.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.entities.IPO;
import com.backend.entities.IPOApplication;
import com.backend.entities.User;

@Repository
public interface IPOApplicationRepository extends JpaRepository<IPOApplication, Long> {

    List<IPOApplication> findByUser(User user);

    void deleteByUser(User user);

    boolean existsByUserAndIpo(User user, IPO ipo);
    Optional<IPOApplication> findById(Long id);

}