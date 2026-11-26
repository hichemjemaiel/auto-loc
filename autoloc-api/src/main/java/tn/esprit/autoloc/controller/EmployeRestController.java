package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import tn.esprit.autoloc.entity.dto.EmployeDto;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@Tag(name = "Employe Management", description = "Endpoints pour la gestion des employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeService employeService;

    @Operation(summary = "Ajouter un nouvel employé")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDto addEmploye(@Valid @RequestBody EmployeDto dto) {
        return employeService.addEmploye(dto);
    }

    @Operation(summary = "Mettre à jour un employé existant")
    @PutMapping("/{id}")
    public EmployeDto updateEmploye(@PathVariable("id") Long idEmploye,
                                    @Valid @RequestBody EmployeDto dto) {
        return employeService.updateEmploye(idEmploye, dto);
    }

    @Operation(summary = "Récupérer un employé par son ID")
    @GetMapping("/{id}")
    public EmployeDto retrieveEmploye(@PathVariable("id") Long idEmploye) {
        return employeService.retrieveEmploye(idEmploye);
    }

    @Operation(summary = "Récupérer la liste de tous les employés")
    @GetMapping
    public List<EmployeDto> retrieveAllEmployes() {
        return employeService.retrieveAllEmployes();
    }

    @Operation(summary = "Supprimer un employé par son ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmploye(@PathVariable("id") Long idEmploye) {
        employeService.deleteEmploye(idEmploye);
    }

    @Operation(summary = "Affecter un employé à une agence")
    @PutMapping("/{idEmploye}/affecter-agence/{idAgence}")
    public EmployeDto affecterEmploye(@PathVariable("idEmploye") Long idEmploye,
                                      @PathVariable("idAgence") Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }

    @Operation(summary = "Désaffecter un employé de son agence")
    @PutMapping("/{idEmploye}/desaffecter-agence")
    public EmployeDto desaffecterEmploye(@PathVariable("idEmploye") Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }
}