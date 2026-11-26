package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import tn.esprit.autoloc.entity.Employe;
import tn.esprit.autoloc.entity.dto.EmployeDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "idAgence")
    EmployeDto toDto(Employe employe);

    List<EmployeDto> toDtoList(List<Employe> employes);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDto dto);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntityFromDto(EmployeDto dto, @MappingTarget Employe employe);
}