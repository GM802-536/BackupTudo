
package Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class Bairro {
    @Id
    @GeneratedValue
    private Long id;
    
    private String nome;
    
}