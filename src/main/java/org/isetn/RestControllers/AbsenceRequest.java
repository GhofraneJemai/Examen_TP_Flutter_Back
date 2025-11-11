package org.isetn.RestControllers;

import java.time.LocalDate;

public class AbsenceRequest {
    private Long id;
    private Long nce;
    private Long codMat;
    private LocalDate dateA;
    private int nha;

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNce() {
        return nce;
    }

    public void setNce(Long nce) {
        this.nce = nce;
    }

    public Long getCodMat() {
        return codMat;
    }

    public void setCodMat(Long codMat) {
        this.codMat = codMat;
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
