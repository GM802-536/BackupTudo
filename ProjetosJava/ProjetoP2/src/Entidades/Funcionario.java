
package Entidades;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Funcionario {
    
    @Id
    @GeneratedValue
    private Long id;
    
    private String nome;
    private String cpf;
    private String rg;
    
    @OneToMany (mappedBy = "funcionario")
    private List<Telefone> telefones;
    
    @OneToOne
    @JoinColumn(name = "login_id")
    private Login login;
}
