package com.tpjax.web;

import com.tpjax.entities.Compte;
import com.tpjax.repositories.CompteRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class CompteController {
    private final CompteRepository compteRepository;

    public CompteController(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @GetMapping("/")
    public String home(){
        return "API is running. Try /comptes or /h2-console";
    }

    @GetMapping("/comptes")
    public List<Compte> all(){
        return compteRepository.findAll();
    }

    @GetMapping("/comptes/{id}")
    public Optional<Compte> one(@PathVariable Long id){
        return compteRepository.findById(id);
    }
}
