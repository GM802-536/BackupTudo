package br.unigran.controle;

import br.unigran.conexoes.ConexaoJDBC;
import br.unigran.models.Produto;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class ProdutoControle {

    // Construtor da classe ProdutoControle
    public ProdutoControle() {
    }
    
    // Método para salvar um novo produto
    public void salvar(String[] dadosProduto) throws SQLException{
        int erro = 0; // Variável para controlar se houve erro na validação
        Produto produto = new Produto(); // Criação de um novo objeto Produto
        valida(erro, produto, dadosProduto); // Chama a validação dos dados do produto
        
        // Se não houve erro, salva o produto no banco de dados
        if(erro == 0){
            ConexaoJDBC dao = new ConexaoJDBC(); // Cria uma conexão com o banco de dados
            dao.salvar(produto); // Chama o método para salvar o produto no banco
        }
    }

    // Método de validação dos dados recebidos para o produto
    public void valida(int erro, Produto produto, String[] dadosProduto){
        
        // Verifica se o id do produto não está vazio e valida o valor
        if(!dadosProduto[0].isEmpty()){
            Integer id = Integer.valueOf(dadosProduto[0]); // Converte o id para Integer
            produto.setId(id); // Define o id do produto
        } else erro++; // Incrementa o erro caso o id esteja vazio
        
        // Verifica se o nome do produto não está vazio e valida o valor
        if(!dadosProduto[1].isEmpty()){
            produto.setNome(dadosProduto[1]); // Define o nome do produto
        } else erro++; // Incrementa o erro caso o nome esteja vazio
        
        // Verifica se a descrição do produto não está vazia e valida o valor
        if(!dadosProduto[2].isEmpty()){
            produto.setDescricao(dadosProduto[2]); // Define a descrição do produto
        } else erro++; // Incrementa o erro caso a descrição esteja vazia
        
        // Verifica se o valor do produto não está vazio e valida o valor
        if(!dadosProduto[3].isEmpty()){
            produto.setValor(Double.valueOf(dadosProduto[3])); // Converte o valor para Double
        } else erro++; // Incrementa o erro caso o valor esteja vazio
    }

    // Método para listar todos os produtos cadastrados
    public List listar() throws SQLException{
        ConexaoJDBC con = new ConexaoJDBC(); // Cria uma conexão com o banco de dados
        List<Produto> res = con.consulta("produto"); // Faz uma consulta no banco de dados para obter todos os produtos
        List aux = new LinkedList(); // Lista auxiliar para armazenar os resultados
        
        // Para cada produto retornado, adiciona na lista auxiliar o nome e o valor do produto
        for (Produto re : res) {
            aux.add(new Object[]{re.getNome(), re.getValor()}); // Adiciona o nome e valor do produto
        }
        
        return aux; // Retorna a lista auxiliar com os dados dos produtos
    }
}
