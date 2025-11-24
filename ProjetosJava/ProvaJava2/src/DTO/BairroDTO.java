package DTO;

import models.Bairro;

public class BairroDTO extends InterfaceDTO {
    private Long id; 
    private String nome;

    public BairroDTO() {
    }
    public BairroDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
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

    public Bairro toModel(){
        Bairro bairro = new Bairro();
        bairro.setId(id);
        bairro.setNome(nome);
        return bairro;
    }


    public BairroDTO fromModel(Bairro bairro){
        return new BairroDTO(bairro.getId(), bairro.getNome());
    }
    
    @Override
    public String[] getColunas(){
        return new String[]{"ID", "Nome"};
    }
    
    @Override
    public Object[] getDados(){
        return new Object[]{id, nome};
    }

    @Override
    public String toString() {
        return "BairroDTO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}

