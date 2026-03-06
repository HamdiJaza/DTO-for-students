package tn.esprit.dto.services;

import tn.esprit.dto.dtos.EquipeDTO;
import java.util.List;

public interface IEquipeService {
    EquipeDTO addEquipe(EquipeDTO equipeDTO);
    List<EquipeDTO> getAllEquipes();
}
