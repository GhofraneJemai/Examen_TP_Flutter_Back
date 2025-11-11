package org.isetn.entities;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Absence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "nce") // correspond à #NCE
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "codMat") // correspond à #CodMat
    private Matiere matiere;

    private LocalDate dateA;

    private int nha; // Nombre d'heures d'absence

    public Absence() {
    }

    public Absence(Etudiant etudiant, Matiere matiere, LocalDate dateA, int nha) {
        this.etudiant = etudiant;
        this.matiere = matiere;
        this.dateA = dateA;
        this.nha = nha;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }

    public LocalDate getDateA() {
        return dateA;
    }

    public void setDateA(LocalDate dateA) {
        this.dateA = dateA;
    }

    public int getNha() {
        return nha;
    }

    public void setNha(int nha) {
        this.nha = nha;
    }
}
