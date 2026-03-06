package tn.esprit.dto.mappers;

import org.mapstruct.Mapper;
import tn.esprit.dto.entities.Equipe;
import tn.esprit.dto.dtos.EquipeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipeMapper {
    EquipeDTO toDTO(Equipe equipe);
    Equipe toEntity(EquipeDTO equipeDTO);
    List<EquipeDTO> toDTOs(List<Equipe> equipes);
}