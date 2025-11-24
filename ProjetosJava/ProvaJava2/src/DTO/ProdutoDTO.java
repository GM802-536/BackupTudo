package DTO;

import models.Carrinho;
import models.Produto;

import java.util.ArrayList;
import java.util.List;

public class ProdutoDTO extends InterfaceDTO {
    private Long id;
    private String nome;
    private Double valor_unitario;
    private List<Long> carrinhos_id;

    public ProdutoDTO(Long id, String nome, Double valor_unitario, List<Long> carrinhos_id) {
        this.id = id;
        this.nome = nome;
        this.valor_unitario = valor_unitario;
        this.carrinhos_id = carrinhos_id;
    }

    public ProdutoDTO(){
        carrinhos_id = new java.util.ArrayList<>();
    }

    public Produto toModel(){
        Produto produto = new Produto();
        produto.setId(id==null?0:id);
        produto.setNome(nome);
        produto.setValorUnitario(valor_unitario);

        produto.setCarrinhos(carrinhos_id.stream()
                .map(c -> new Carrinho(c, null, null, null))
                .toList()
        );
        return produto;
    }

    public ProdutoDTO fromModel(Produto produto){
        return new ProdutoDTO(produto.getId(), produto.getNome(), produto.getValorUnitario(),
                produto.getCarrinhos()==null?new ArrayList<>() : produto.getCarrinhos().stream().map(carrinho -> carrinho.getId()).toList());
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

    public Double getValor_unitario() {
        return valor_unitario;
    }

    public void setValor_unitario(Double valor_unitario) {
        this.valor_unitario = valor_unitario;
    }

    public List<Long> getCarrinhos_id() {
        return carrinhos_id;
    }

    public void setCarrinhos_id(List<Long> carrinhos_id) {
        this.carrinhos_id = carrinhos_id;
    }

    @Override
    public String[] getColunas() {
        return new String[] {"ID", "Nome", "Valor"};
    }

    @Override
    public Object[] getDados() {
        return new Object[]{id, nome, valor_unitario};
    }
}
