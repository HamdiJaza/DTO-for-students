package tn.esprit.dto.mappers;

import org.mapstruct.Mapper;
import tn.esprit.dto.entities.Equipe;
import tn.esprit.dto.dtos.EquipeDTO;

@Mapper(componentModel = "spring")
public interface EquipeMapper {
    EquipeDTO toDto(Equipe equipe);
    Equipe toEntity(EquipeDTO equipeDTO);
}