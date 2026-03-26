package com.note.repository;

import com.note.model.Demande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeRepo extends JpaRepository<Demande, Long> {
    // Rechercher par ID exact
    @Query("SELECT d FROM Demande d WHERE d.id = :id")
    List<Demande> findByIdExact(Long id);
}