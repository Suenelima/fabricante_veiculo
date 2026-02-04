package com.example.veiculo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "veiculo")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;
    private Integer ano;
    private Double preco;

    @ManyToMany(mappedBy = "veiculos")
    @JsonBackReference
    private List<Fabricante> fabricantes;
}
