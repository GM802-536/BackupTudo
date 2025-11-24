package Entidades;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Login {
    
    @Id
    @GeneratedValue
    private Long id;
    
    private String senha;
    private String login_funcionario;

}