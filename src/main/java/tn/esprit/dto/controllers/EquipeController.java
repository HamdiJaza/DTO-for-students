package tn.esprit.dto.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.dto.dtos.EquipeDTO;
import tn.esprit.dto.services.EquipeService;

@RestController
@RequestMapping("/equipes")
@AllArgsConstructor
public class EquipeController {
    private final EquipeService equipeService;

    @GetMapping("/{id}")
    public EquipeDTO getEquipe(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }
    @PostMapping
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        return equipeService.saveEquipe(equipeDTO);
    }
}