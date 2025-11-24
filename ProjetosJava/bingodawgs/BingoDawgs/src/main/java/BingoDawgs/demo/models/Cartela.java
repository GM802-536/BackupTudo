package BingoDawgs.demo.models;

import jakarta.persistence.*;

@Entity
@Table(name = "cartelas")
public class Cartela {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // tamanho = 5 se for cartela 5x5, por exemplo
    private int tamanho;

    @ManyToOne
    private Usuario usuario;

    // Neste caso, para representar cada posição (célula) da cartela, criamos outra entidade (CartelaPrompt).
    // getters e setters
}