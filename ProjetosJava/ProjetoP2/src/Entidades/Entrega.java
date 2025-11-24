
package Entidades;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Entrega {
    
    @Id
    @GeneratedValue
    private Long id;
    
    @ManyToOne 
    @JoinColumn (name = "cliente_id")
    private Cliente cliente;
    
    @OneToOne
    @JoinColumn (name= "delivery_id")
    private Delivery delivery;
    
    @OneToOne
    @JoinColumn (name = "pedido_id")
    private Pedido pedido;
    
    @OneToOne
    @JoinColumn (name = "status_pedido_id")
    private Status_pedido status_pedido;
}
