
package Entidades;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Telefone {
    
    @Id
    @GeneratedValue
    private Long id;
    
    @ManyToOne
    @JoinColumn (name = "funcionario_id")
    private Funcionario funcionario;
    
    @ManyToOne
    @JoinColumn (name = "cliente_id")
    private Cliente cliente;
    
    
    private int ddd;
    private int numero;
    
    
}
