package org.example.lojajpa.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "TBPRODUTOS")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Preencha o nome do produto")
    private String nome;

    @NotNull(message = "Tem que colocar o preço")
    @Positive
    private Double preco;

    @NotNull(message = "Tem que colocar a quantidade")
    @Positive
    private Integer quantidade;

    public Produto(){

    }

}
