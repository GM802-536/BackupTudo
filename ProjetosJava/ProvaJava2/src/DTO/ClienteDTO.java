package DTO;

import models.Cliente;
import models.Entrega;
import models.Pedido;
import models.Telefone;

import java.util.ArrayList;
import java.util.List;

public class ClienteDTO extends InterfaceDTO {
    private Long id;
    private String nome;
    private List<String> telefones;
    private List<String> entregas;
    private List<String> pedidos;

    public ClienteDTO(Long id, String nome, List<String> telefones, List<String> entregas, List<String> pedidos) {
        this.id = id;
        this.nome = nome;
        this.telefones = telefones;
        this.entregas = entregas;
        this.pedidos = pedidos;
    }
    public ClienteDTO() {
        telefones = new ArrayList<>();
        entregas = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public Cliente toModel(){
        Cliente cliente = new Cliente();
        cliente.setId(this.id);
        cliente.setNome(this.nome);

        if(this.telefones != null && !this.telefones.isEmpty()) {
            List<Telefone> telefones = this.telefones.stream()
                    .map(fone -> {
                        Telefone telefone = new Telefone();
                        telefone.setNumero(fone);
                        telefone.setCliente_id(cliente.getId()==null?0:cliente.getId());
                        telefone.setDd(fone.substring(0, 2));
                        return telefone;
                    })
                    .toList();
            cliente.setTelefones(telefones);
        }else cliente.setTelefones(new ArrayList<>());

        return cliente;
    }

    public ClienteDTO fromModel(Cliente cliente){
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefones()!= null ? cliente.getTelefones().stream().map(telefone -> telefone.getNumero()).toList(): new ArrayList<>(),
                cliente.getEntregas()!=null ? cliente.getEntregas().stream().map(entrega -> entrega.getId().toString()).toList(): new ArrayList<>(),
                cliente.getPedidos() != null ? cliente.getPedidos().stream().map(pedido -> pedido.getNumero_pedido().toString()).toList(): new ArrayList<>()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<String> telefones) {
        this.telefones = telefones;
    }

    @Override
    public String[] getColunas() {
        return new String[]{"ID", "Nome", "Telefones"};
    }

    @Override
    public Object[] getDados() {
        String telefonesFormatados = String.join(", ", this.getTelefones());
        return new Object[]{id, nome, telefonesFormatados};
    }
}
