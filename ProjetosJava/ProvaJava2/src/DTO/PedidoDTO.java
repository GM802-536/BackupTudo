package DTO;

import models.Carrinho;
import models.Entrega;
import models.Pedido;
import models.Reembolso;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDTO extends InterfaceDTO{
    private Long id;
    private LocalTime hora_pedido;
    private String numero_pedido;
    private Long cliente_id;
    private LocalDate data_pedido;
    private Long entrega_id;
    private Long reembolso_id;
    private List<Long> carrinhos_id;

    public PedidoDTO() {
        carrinhos_id= new ArrayList<>();
    }

    public PedidoDTO(Long id, LocalTime hora_pedido, String numero_pedido, Long cliente_id, LocalDate data_pedido, Long entrega_id, Long reembolso_id, List<Long> carrinhos_id) {
        this.id = id;
        this.hora_pedido = hora_pedido;
        this.numero_pedido = numero_pedido;
        this.cliente_id = cliente_id;
        this.data_pedido = data_pedido;
        this.entrega_id = entrega_id;
        this.reembolso_id = reembolso_id;
        this.carrinhos_id = carrinhos_id;
    }

    public Pedido toModel(){
        Pedido pedido = new Pedido();
        pedido.setNumero_pedido(numero_pedido);
        pedido.setId(id==null?0:id);
        pedido.setHora_pedido(hora_pedido);
        pedido.setData_pedido(data_pedido);
        pedido.setCliente_id(cliente_id==null?0:cliente_id);

        pedido.setReembolso(new Reembolso(reembolso_id==null?0:reembolso_id, null, id));
        pedido.setEntrega(new Entrega(entrega_id, null, cliente_id, id, null, null));
        pedido.setCarrinhos(carrinhos_id.stream()
                .map(c -> {
                    Carrinho carrinho = new Carrinho();
                    carrinho.setId(c);
                    return carrinho;
                })
                .toList());
        return pedido;
    }

    public PedidoDTO fromModel(models.Pedido pedido){
        return new PedidoDTO(pedido.getId(), pedido.getHora_pedido(), pedido.getNumero_pedido(),
                pedido.getCliente_id(), pedido.getData_pedido(), pedido.getEntrega().getId(), pedido.getReembolso().getId(),
                pedido.getCarrinhos().stream().map(Carrinho::getId).toList());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getHora_pedido() {
        return hora_pedido;
    }

    public void setHora_pedido(LocalTime hora_pedido) {
        this.hora_pedido = hora_pedido;
    }

    public String getNumero_pedido() {
        return numero_pedido;
    }

    public void setNumero_pedido(String numero_pedido) {
        this.numero_pedido = numero_pedido;
    }

    public Long getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(Long cliente_id) {
        this.cliente_id = cliente_id;
    }

    public LocalDate getData_pedido() {
        return data_pedido;
    }

    public void setData_pedido(LocalDate data_pedido) {
        this.data_pedido = data_pedido;
    }

    public Long getEntrega_id() {
        return entrega_id;
    }

    public void setEntrega_id(Long entrega_id) {
        this.entrega_id = entrega_id;
    }

    public List<Long> getCarrinhos_id() {
        return carrinhos_id;
    }

    public void setCarrinhos_id(List<Long> carrinhos_id) {
        this.carrinhos_id = carrinhos_id;
    }

    public Long getReembolso_id() {
        return reembolso_id;
    }

    public void setReembolso_id(Long reembolso_id) {
        this.reembolso_id = reembolso_id;
    }

    @Override
    public String[] getColunas() {
        return new String[0];
    }

    @Override
    public Object[] getDados() {
        return new Object[0];
    }
}
