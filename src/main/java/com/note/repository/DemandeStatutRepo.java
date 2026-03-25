package com.note.repository;

import com.note.model.DemandeStatut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DemandeStatutRepo extends JpaRepository<DemandeStatut, Long> {
    List<DemandeStatut> findByDemandeId(Long demandeId);
}