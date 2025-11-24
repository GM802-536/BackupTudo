package model;

public class Veiculo {
    public String nome;
    public String marca;
    public String cor;
    public Double km;
    public Double valor;
    
        public Veiculo (String nome, String marca, String cor, Double km, Double valor){
            this.nome = nome;
            this.marca = marca;
            this.cor = cor;
            this.km = km;
            this.valor = valor;
        }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setKm(Double km) {
        this.km = km;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
    
    @Override
    public String toString() {
        return "Nome: " + nome + ", Marca: " + marca + ", Cor: " + cor;
    }
}
