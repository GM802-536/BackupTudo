package DTO;

import models.Cartao;
import models.Dinheiro;
import models.MetPagamento;

public class MetPagamentoDTO{
    private Long id;
    private String pix;
    private Long dinheiro_id;
    private Long cartao_id;
    private Long pagamento_id;

    public MetPagamentoDTO(){

    }

    public MetPagamentoDTO(Long id, String pix, Long dinheiro_id, Long cartao_id, Long pagamento_id) {
        this.id = id;
        this.pix = pix;
        this.dinheiro_id = dinheiro_id;
        this.cartao_id = cartao_id;
        this.pagamento_id = pagamento_id;
    }

    public MetPagamento toModel() {
        MetPagamento metPagamento = new MetPagamento();
        metPagamento.setId(id == null ? 0 : id);
        metPagamento.setPix(pix);
        metPagamento.setDinheiro(new Dinheiro(dinheiro_id == null ? 0 : dinheiro_id));
        metPagamento.setCartao(new Cartao(cartao_id==null?0:cartao_id));
        metPagamento.setPagamento(new PagamentoDTO(pagamento_id==null?0:pagamento_id).toModel());
        return metPagamento;
    }

    public MetPagamentoDTO fromModel(models.MetPagamento metPagamento){
        return new MetPagamentoDTO(metPagamento.getId()==null?0: metPagamento.getId(), metPagamento.getPix(), metPagamento.getDinheiro().getId(),
                metPagamento.getCartao().getId(), metPagamento.getPagamento().getId());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPix() {
        return pix;
    }

    public void setPix(String pix) {
        this.pix = pix;
    }

    public Long getDinheiro_id() {
        return dinheiro_id;
    }

    public void setDinheiro_id(Long dinheiro_id) {
        this.dinheiro_id = dinheiro_id;
    }

    public Long getCartao_id() {
        return cartao_id;
    }

    public void setCartao_id(Long cartao_id) {
        this.cartao_id = cartao_id;
    }

    public Long getPagamento_id() {
        return pagamento_id;
    }

    public void setPagamento_id(Long pagamento_id) {
        this.pagamento_id = pagamento_id;
    }
}
