package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.dto.EmployeDto;

import java.util.List;

public interface IEmployeService {
    EmployeDto addEmploye(EmployeDto dto);
    EmployeDto updateEmploye(Long idEmploye, EmployeDto dto);
    EmployeDto retrieveEmploye(Long idEmploye);
    List<EmployeDto> retrieveAllEmployes();
    void deleteEmploye(Long idEmploye);
    EmployeDto affecterEmploye(Long idEmploye, Long idAgence);
    EmployeDto desaffecterEmploye(Long idEmploye);
}

