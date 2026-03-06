package tn.esprit.dto.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.dto.dtos.EquipeDTO;
import tn.esprit.dto.entities.Equipe;
import tn.esprit.dto.mappers.EquipeMapper;
import tn.esprit.dto.repositories.EquipeRepository;

@Service
@AllArgsConstructor
public class EquipeService {
    private final EquipeRepository equipeRepository;
    private final EquipeMapper mapper;

    public EquipeDTO getEquipeById(Long id) {
        return equipeRepository.findById(id)
                .map(mapper::toDto) // Mapping automatique en 1 ligne
                .orElseThrow(() -> new RuntimeException("Equipe non trouvée"));
    }
    public EquipeDTO saveEquipe(EquipeDTO equipeDTO) {
        // On transforme le DTO reçu en Entité pour la base de données
        Equipe equipe = mapper.toEntity(equipeDTO);
        Equipe savedEquipe = equipeRepository.save(equipe);
        // On renvoie le DTO de l'objet sauvegardé
        return mapper.toDto(savedEquipe);
    }
}