
package Entidades;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Pedido {
    
    @Id
    @GeneratedValue
    private Long id;
    
    
    
    @OneToOne
    @JoinColumn (name = "status_pedido_id")
    private Status_pedido status_pedido;
}
