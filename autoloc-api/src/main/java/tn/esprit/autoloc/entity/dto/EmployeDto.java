package tn.esprit.autoloc.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.enums.RoleEmploye;

public class EmployeDto {
    private Long idEmploye;

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @NotNull
    private RoleEmploye role;

    // Optional: agency id
    private Long idAgence;

    public EmployeDto(Long idEmploye, String nom, String prenom, RoleEmploye role, Long idAgence) {
        this.idEmploye = idEmploye;
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
        this.idAgence = idAgence;
    }

    public EmployeDto() {
    }

    public Long getIdEmploye() {
        return idEmploye;
    }

    public void setIdEmploye(Long idEmploye) {
        this.idEmploye = idEmploye;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public RoleEmploye getRole() {
        return role;
    }

    public void setRole(RoleEmploye role) {
        this.role = role;
    }

    public Long getIdAgence() {
        return idAgence;
    }

    public void setIdAgence(Long idAgence) {
        this.idAgence = idAgence;
    }
}
