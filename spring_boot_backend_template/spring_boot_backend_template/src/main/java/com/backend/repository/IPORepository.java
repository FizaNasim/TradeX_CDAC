package com.backend.repository;

import com.backend.entities.IPO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IPORepository extends JpaRepository<IPO, Long> {


}