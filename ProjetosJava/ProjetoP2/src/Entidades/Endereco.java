
package Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;

@Entity
public class Endereco {
    @Id
    @GeneratedValue
    private Long id;
    
    private String rua;
    private int cep;
    private float distancia;
    
    
    @OneToOne
    @JoinColumn (name = "bairro_id")
    private Bairro bairro;
    
    
    
}
