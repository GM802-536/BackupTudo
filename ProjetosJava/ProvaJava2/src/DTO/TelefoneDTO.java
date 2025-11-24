package DTO;

import models.Telefone;

public class TelefoneDTO extends InterfaceDTO{
    private Long id;
    private String dd;
    private String numero;
    private Long funcionario_id;
    private Long cliente_id;

    public TelefoneDTO() {

    }

    public TelefoneDTO(Long id, String dd, String numero, Long funcionario_id, Long cliente_id) {
        this.id = id==null?0:id;
        this.dd = dd;
        this.numero = numero;
        this.funcionario_id = funcionario_id==null?0:funcionario_id;
        this.cliente_id = cliente_id==null?0:cliente_id;
    }

    public Telefone toModel(){
        Telefone telefone = new Telefone();
        telefone.setId(id);
        telefone.setDd(dd);
        telefone.setNumero(numero);
        telefone.setFuncionario_id(funcionario_id);
        telefone.setCliente_id(cliente_id);

        return telefone;

    }

    public TelefoneDTO fromModel(Telefone telefone){
        return new TelefoneDTO(
                telefone.getId(),
                telefone.getDd(),
                telefone.getNumero(),
                telefone.getFuncionario_id(),
                telefone.getCliente_id());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDd() {
        return dd;
    }

    public void setDd(String dd) {
        this.dd = dd;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Long getFuncionario_id() {
        return funcionario_id;
    }

    public void setFuncionario_id(Long funcionario_id) {
        this.funcionario_id = funcionario_id;
    }

    public Long getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(Long cliente_id) {
        this.cliente_id = cliente_id;
    }

    @Override
    public String[] getColunas() {
        return new String[]{"ID", "DD", "Numero", "Cliente_id", "Funcionario_id"};
    }

    @Override
    public Object[] getDados() {
        return new Object[]{id, dd, numero, cliente_id, funcionario_id};
    }
}
