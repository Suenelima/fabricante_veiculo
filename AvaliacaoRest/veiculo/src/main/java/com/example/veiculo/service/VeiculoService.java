package com.example.veiculo.service;

import com.example.veiculo.entity.Veiculo;
import com.example.veiculo.repository.FabricanteRepository;
import com.example.veiculo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final FabricanteRepository fabricanteRepository;

    public VeiculoService(VeiculoRepository veiculoRepository,
                          FabricanteRepository fabricanteRepository) {
        this.veiculoRepository = veiculoRepository;
        this.fabricanteRepository = fabricanteRepository;
    }

    public List<Veiculo> findAll() {
        return veiculoRepository.findAll();
    }

    public Veiculo findById(Long id) {
        Veiculo v = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
        return v;
    }

    public Veiculo create(Veiculo v) {
        return  veiculoRepository.save(v);
    }

    public Veiculo update(Long id, Veiculo veiculo) {
        Veiculo v = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

        veiculo.setId(v.getId());
        return veiculoRepository.save(v);
    }

    @Transactional
    public void delete(Long id) {
        Veiculo v = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

        // Remove vínculo N:N
        if (v.getFabricantes() != null) {
            v.getFabricantes().forEach(f -> f.getVeiculos().remove(v));
            v.getFabricantes().clear();
        }

        veiculoRepository.delete(v);
    }
}
