/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arquivo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author User
 */
public class Arquivo {
    public static String ler(File arquivo) throws FileNotFoundException, IOException{
        FileReader leitura = new FileReader(arquivo);
        StringBuilder txt = new StringBuilder();
        int c;
        while((c=leitura.read())!= -1){
            txt.append((char)c);
        }
        leitura.close();
        return txt.toString();
    }
    
    public static void salvar(File arquivo, String texto) throws IOException{
        FileWriter escrita = new FileWriter(arquivo);
        escrita.write(texto);
        escrita.close();
    }
}
