package org.isetn.repository;

import java.util.List;

import org.isetn.entities.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    // Trouver toutes les notes pour un étudiant
    List<Note> findByEtudiant_Id(Long etudiantId);

    // Trouver toutes les notes pour une matière
    List<Note> findByMatiere_CodMat(Long matiereId);
    
    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :idEtudiant")
    Float moyenneEtudiant(Long idEtudiant);
}
