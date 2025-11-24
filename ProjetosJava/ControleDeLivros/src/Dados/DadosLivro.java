/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dados;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import model.Livro;
import tela.Tabela;

/**
 *
 * @author User
 */
public class DadosLivro {
    private static List <Livro>lista = new ArrayList<>();
    private static int nCadastros=0;
    
    public static boolean cadastro(String autor, String titulo, String anoLancamento) {
        if(!verificaDuplicado(autor, titulo, anoLancamento)){
            lista.add(new Livro(autor, titulo, anoLancamento));
            nCadastros++;
            return true;
        }
        return false;
    }
    
    public static void remover(Livro livroRemover) {
        
        if (lista.remove(livroRemover)){
            nCadastros--;
        }
    
    }
    
    public static boolean editar(String autorNovo, String tituloNovo, String anoLancamentoNovo, Livro livroPraSerEditado){
        for (Livro livro : lista){
            if(livro.equals(livroPraSerEditado)){
                livro.setTitulo(tituloNovo);
                livro.setAutor(autorNovo);
                livro.setAnoLancamento(anoLancamentoNovo);
                return true;
            }
        }
        return false;
    }
    
    public static boolean verificaDuplicado(String autor, String titulo, String anoLancamento){
        for(Livro livro : lista){
            if(livro.getTitulo().equalsIgnoreCase(titulo) && livro.getAutor().equalsIgnoreCase(autor) && livro.getAnoLancamento().equalsIgnoreCase(anoLancamento)){
                return true;
            }
        }
        return false;
    }

    public static List<Livro> getLista() {
        return lista;
    }
    
    public static Object[] getDados(int i){
        return new Object[]{lista.get(i).getAutor(), lista.get(i).getTitulo(), lista.get(i).getAnoLancamento()};
    }
    
    public static String[] getTitulos(){
        return new String[]{"Autor", "Titulo", "Ano de Lancamento"};
    }
    
    
    public static int getnCadastros() {
        return nCadastros;
    }

    public static void setnCadastros(int nCadastros) {
        DadosLivro.nCadastros = nCadastros;
    }

    
    
}

