package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.entity.Agence;
import tn.esprit.autoloc.entity.Employe;
import tn.esprit.autoloc.entity.dto.EmployeDto;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements IEmployeService {

    private static final String EMPLOYE_NOT_FOUND = "Employe introuvable avec l'id : ";
    private static final String AGENCE_NOT_FOUND = "Agence introuvable avec l'id : ";

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeDto addEmploye(EmployeDto dto) {
        Employe employe = employeMapper.toEntity(dto);
        assignAgenceIfPresent(employe, dto.getIdAgence());

        Employe saved = employeRepository.save(employe);
        log.info("Employe cree avec l'id {}", saved.getIdEmploye());
        return employeMapper.toDto(saved);
    }

    @Override
    public EmployeDto updateEmploye(Long idEmploye, EmployeDto dto) {
        Employe employe = findEmploye(idEmploye);

        employeMapper.updateEntityFromDto(dto, employe);
        assignAgenceIfPresent(employe, dto.getIdAgence());

        log.info("Employe {} mis a jour", idEmploye);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeDto retrieveEmploye(Long idEmploye) {
        return employeMapper.toDto(findEmploye(idEmploye));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDto> retrieveAllEmployes() {
        return employeMapper.toDtoList(employeRepository.findAll());
    }

    @Override
    public void deleteEmploye(Long idEmploye) {
        if (!employeRepository.existsById(idEmploye)) {
            throw new ResourceNotFoundException(EMPLOYE_NOT_FOUND + idEmploye);
        }
        employeRepository.deleteById(idEmploye);
        log.info("Employe {} supprime", idEmploye);
    }

    @Override
    public EmployeDto affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = findEmploye(idEmploye);
        employe.setAgence(findAgence(idAgence));

        log.info("Employe {} affecte a l'agence {}", idEmploye, idAgence);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    @Override
    public EmployeDto desaffecterEmploye(Long idEmploye) {
        Employe employe = findEmploye(idEmploye);
        employe.setAgence(null);

        log.info("Employe {} desaffecte de son agence", idEmploye);
        return employeMapper.toDto(employeRepository.save(employe));
    }

    // ---- private helpers ----

    private void assignAgenceIfPresent(Employe employe, Long idAgence) {
        if (idAgence != null) {
            employe.setAgence(findAgence(idAgence));
        }
    }

    private Employe findEmploye(Long idEmploye) {
        return employeRepository.findById(idEmploye)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE_NOT_FOUND + idEmploye));
    }

    private Agence findAgence(Long idAgence) {
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException(AGENCE_NOT_FOUND + idAgence));
    }
}