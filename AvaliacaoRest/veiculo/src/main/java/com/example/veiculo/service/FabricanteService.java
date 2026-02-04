package com.example.veiculo.service;

import com.example.veiculo.entity.Fabricante;
import com.example.veiculo.repository.FabricanteRepository;
import com.example.veiculo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FabricanteService {

    private final FabricanteRepository fabricanteRepository;
    private final VeiculoRepository veiculoRepository;

    public FabricanteService(FabricanteRepository fabricanteRepository,
                             VeiculoRepository veiculoRepository) {
        this.fabricanteRepository = fabricanteRepository;
        this.veiculoRepository = veiculoRepository;
    }

    public List<Fabricante> findAll() {
        return fabricanteRepository.findAll();
    }

    public Fabricante findById(Long id) {
        Fabricante f = fabricanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fabricante não encontrado"));
        return (f);
    }

    public Fabricante create(Fabricante f) {
        return fabricanteRepository.save(f);
    }

    public Fabricante update(Long id, Fabricante fabricante) {
        Fabricante f = fabricanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fabricante não encontrado"));
        fabricante.setId(f.getId());
        return fabricanteRepository.save(f);
    }


    @Transactional
    public void delete(Long id) {
        Fabricante f = fabricanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fabricante não encontrado"));

        // Remove vínculo N:N
        if (f.getVeiculos() != null) {
            f.getVeiculos().forEach(v -> v.getFabricantes().remove(f));
            f.getVeiculos().clear();
        }

        fabricanteRepository.delete(f);
    }

}
