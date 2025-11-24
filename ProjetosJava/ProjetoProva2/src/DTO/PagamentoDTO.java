package DTO;

import models.Pagamento;

public class PagamentoDTO {
    private Long id;
    private Long met_pagamento_id;
    private Long pedido_id;
    private Long cupom_id;

    public PagamentoDTO(Long id, Long met_pagamento_id, Long pedido_id, Long cupom_id) {
        this.id = id;
        this.met_pagamento_id = met_pagamento_id;
        this.pedido_id = pedido_id;
        this.cupom_id = cupom_id;
    }

    public PagamentoDTO(){};

    public PagamentoDTO(Long l) {
        this.id = l;
    }

    public Pagamento toModel(){
        return new Pagamento(id==null?0:id, met_pagamento_id, pedido_id, cupom_id);
    }

    public PagamentoDTO fromModel(Pagamento pagamento){
        return new PagamentoDTO(pagamento.getId()==null?0:pagamento.getId(), pagamento.getMetPagamento_id(), pagamento.getPedido_id(), pagamento.getCupom_id());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMet_pagamento_id() {
        return met_pagamento_id;
    }

    public void setMet_pagamento_id(Long met_pagamento_id) {
        this.met_pagamento_id = met_pagamento_id;
    }

    public Long getPedido_id() {
        return pedido_id;
    }

    public void setPedido_id(Long pedido_id) {
        this.pedido_id = pedido_id;
    }

    public Long getCupom_id() {
        return cupom_id;
    }

    public void setCupom_id(Long cupom_id) {
        this.cupom_id = cupom_id;
    }
}
