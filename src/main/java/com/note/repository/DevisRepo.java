package com.note.repository;

import com.note.model.Devis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DevisRepo extends JpaRepository<Devis, Long> {
}