
package Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;

@Entity
public class Cliente {
    @Id
    @GeneratedValue
    private Long id;
    
    private String nome;
    
    @OneToMany (mappedBy = "cliente")
    private List<Telefone> telefones;
    
}
