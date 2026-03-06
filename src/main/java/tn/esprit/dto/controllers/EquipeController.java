package tn.esprit.dto.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.dto.dtos.EquipeDTO;
import tn.esprit.dto.services.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipes")
@RequiredArgsConstructor
public class EquipeController {

    private final IEquipeService equipeService;

    @PostMapping
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        return equipeService.addEquipe(equipeDTO);
    }

    @GetMapping
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes();
    }
}
