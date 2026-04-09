package org.example.livraria.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Titulo é obrigatorio")
    private String titulo;

    @NotBlank(message = "Informe o Autor")
    private String autor;

    @NotNull(message = "Informe o Preço")
    @Positive(message = "O Preço tem que ser positivo")
    private Double preco;

    @Min(value = 0, message = "O Estoque não pode ser menor que zero")
    @Max(value = 67, message = "Calma la amigao ja tem muito livro aqui")
    private Integer estoque;

    @NotBlank(message = "Informe o ISBM")
    @Column(unique = true)
    private String isbm;

    public Livro(){}
}
