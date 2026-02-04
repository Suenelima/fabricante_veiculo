package com.example.veiculo.controller;

import com.example.veiculo.entity.Veiculo;
import com.example.veiculo.service.VeiculoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("veiculos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @GetMapping
    public List<Veiculo> all() {
        return veiculoService.findAll();
    }

    @GetMapping("/{id}")
    public Veiculo getById(@PathVariable Long id) {
        return veiculoService.findById(id);
    }

    @PostMapping
    public Veiculo create(@RequestBody Veiculo dto) {
        return veiculoService.create(dto);
    }

    @PutMapping("/{id}")
    public Veiculo update(
            @PathVariable Long id,
            @RequestBody Veiculo dto) {
        return veiculoService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        veiculoService.delete(id);
    }

}
