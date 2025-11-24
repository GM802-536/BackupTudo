package BingoDawgs.demo.models;

import jakarta.persistence.*;

@Entity
@Table(name = "cartelas-prompts")
public class CartelaPrompt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cartela cartela;

    @ManyToOne
    private Prompt prompt;

    private int linha;
    private int coluna;

    // getters e setters
}