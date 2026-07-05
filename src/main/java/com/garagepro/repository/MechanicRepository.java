package com.garagepro.repository;

import com.garagepro.entity.Mechanic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MechanicRepository
        extends JpaRepository<Mechanic, Long> {

    Optional<Mechanic> findByEmail(String email);

}