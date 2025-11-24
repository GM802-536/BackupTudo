
package Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Delivery {
    @Id
    @GeneratedValue
    private Long id;
    
    private int numero;
    private String complemento;
    private String chaveEntrega;
    
    @OneToOne
    @JoinColumn (name= "endereco_id")
    private Endereco endereco;
}
