
package Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;

@Entity
public class Taxa_entrega {
    @Id
    @GeneratedValue
    private Long id;
    
    private float taxa_entrega;

    @OneToOne
    @JoinColumn (name = "endereco_id")
    private Endereco endereco;
    

}
