package com.example.veiculo.controller;

import com.example.veiculo.entity.Fabricante;
import com.example.veiculo.service.FabricanteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("fabricantes")
public class FabricanteController {

    private final FabricanteService fabricanteService;

    public FabricanteController(FabricanteService fabricanteService) {
        this.fabricanteService = fabricanteService;
    }

    @GetMapping
    public List<Fabricante> all() {
        return fabricanteService.findAll();
    }

    @GetMapping("/{id}")
    public Fabricante getById(@PathVariable Long id) {
        return fabricanteService.findById(id);
    }

    @PostMapping
    public Fabricante create(@RequestBody Fabricante dto) {
        return fabricanteService.create(dto);
    }

    @PutMapping("/{id}")
    public Fabricante update(
            @PathVariable Long id,
            @RequestBody Fabricante dto) {
        return fabricanteService.update(id, dto);
    }
//TRATAR ERROS QUAL USA
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        fabricanteService.delete(id);
    }

}
