package DTO;

import models.Funcionario;
import models.Telefone;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class FuncionarioDTO extends InterfaceDTO {
    private Long id;

    private String nome;
    private String cpf;
    private String rg;
    private Long login_id;
    private List<String> telefones;

    public FuncionarioDTO() {
        telefones = new ArrayList<>();
    }

    public FuncionarioDTO(Long id, String nome, String cpf, String rg, Long login_id, List<String> telefones) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.rg = rg;
        this.login_id = login_id==null?0:login_id;
        this.telefones = telefones;

    }

    public Funcionario toModel(){
        Funcionario funcionario = new Funcionario();

        funcionario.setId(this.id);
        funcionario.setNome(this.nome);
        funcionario.setCpf(this.cpf);
        funcionario.setRg(this.rg);
        funcionario.setLogin_id(this.login_id==null?0:this.login_id);
        if(this.telefones != null && !this.telefones.isEmpty()) {
            List<Telefone> telefones = this.telefones.stream()
                    .map(numero -> {
                        Telefone fone = new Telefone();
                        fone.setNumero(numero);
                        fone.setFuncionario_id(funcionario.getId()==null?0:funcionario.getId());
                        fone.setDd(numero.substring(0, 2));
                        return fone;
                    })
                    .toList();
            funcionario.setTelefones(telefones);
        }
        else funcionario.setTelefones(new LinkedList<>());
        return funcionario;
    }

    public static FuncionarioDTO fromModel(Funcionario funcionario){
        return new FuncionarioDTO(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getCpf(),
                funcionario.getRg(),
                funcionario.getLogin_id(),
                funcionario.getTelefones() != null
                        ? funcionario.getTelefones().stream().map(Telefone::getNumero).collect(Collectors.toList())
                        : new ArrayList<>()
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public Long getLogin_id() {
        return login_id;
    }

    public void setLogin_id(Long login_id) {
        this.login_id = login_id;
    }

    public List<String> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<String> telefones) {
        this.telefones = telefones;
    }

    @Override
    public String[] getColunas() {
        return new String[]{"ID", "Nome", "CPF", "RG", "Telefones", "Login id"};
    }

    @Override
    public Object[] getDados() {
        String telefonesFormatados = String.join(", ", this.getTelefones());
        return new Object[]{id, nome, cpf, rg, telefonesFormatados, login_id};
    }
}
