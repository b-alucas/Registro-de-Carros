package com.carro.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Carro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String nome;

    @ManyToOne(cascade = CascadeType.ALL)
    private Marca marca;

    private Integer ano;
    private String cor;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "carro_proprietario",
        joinColumns = @JoinColumn(name="carro_id"),
        inverseJoinColumns = @JoinColumn(name="proprietario_id")
    )
    private List<Proprietario> proprietarios;
}
