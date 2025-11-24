/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author laboratorio
 */
public class Livro {
    private String autor;
    private String titulo;
    private String anoLancamento;

    public Livro(String autor, String titulo, String anoLancamento) {
        this.autor = autor;
        this.titulo = titulo;
        this.anoLancamento = anoLancamento;
    }

    
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;  
        if (obj == null || getClass() != obj.getClass()) return false; 
        Livro livro = (Livro) obj;
        return Objects.equals(anoLancamento, livro.anoLancamento)&&  
               Objects.equals(titulo, livro.titulo) &&      
               Objects.equals(autor, livro.autor);          
    }


    @Override
    public int hashCode() {
        return Objects.hash(titulo);
    }

}
