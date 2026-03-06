package tn.esprit.dto.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.dto.dtos.EquipeDTO;
import tn.esprit.dto.entities.Equipe;
import tn.esprit.dto.mappers.EquipeMapper;
import tn.esprit.dto.repositories.EquipeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    private final EquipeRepository equipeRepository;
    private final EquipeMapper equipeMapper;

    @Override
    public EquipeDTO addEquipe(EquipeDTO equipeDTO) {
        Equipe equipe = equipeMapper.toEntity(equipeDTO);
        return equipeMapper.toDTO(equipeRepository.save(equipe));
    }

    @Override
    public List<EquipeDTO> getAllEquipes() {
        return equipeMapper.toDTOs(equipeRepository.findAll());
    }
}
