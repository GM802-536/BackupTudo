
package tela;

import Dados.DadosLivro;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import model.Livro;

public class EdtLivro extends JFrame{
    JLabel jlAutor;
    JLabel jlTitulo;
    JLabel jlAno;
    JTextField jtAutor;
    JTextField jtTitulo;
    JTextField jtAno;
    JButton jbSalvar;
    JButton jbSair;
    JPanel painel;
    Livro livroPraSerEditado;
    
    public EdtLivro(Livro livroPraSerEditado){
        setTitle("Remover Livro");
        setLayout(new FlowLayout());
        setSize(400,300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.livroPraSerEditado=livroPraSerEditado;   
        iniciaComponentes();
        
    }
    
    public void iniciaComponentes(){
    jlAutor = new JLabel("Autor :");
    jlTitulo = new JLabel("Titulo :");
    jlAno = new JLabel("Ano :");
    jtAutor = new JTextField();
    jtTitulo = new JTextField();
    jtAno = new JTextField();
    jbSalvar = new JButton("Salvar");
    jbSair = new JButton("Sair");
    
    
    posicionarComponentes();
    acoesComponentes();
    }
    
    private void posicionarComponentes(){
        setLayout(null);
        jlAutor.setBounds(10, 10, 60, 30);
        jtAutor.setBounds(80, 10, 360, 30);
        
        jlTitulo.setBounds(10, 50, 60, 30);
        jtTitulo.setBounds(80, 50, 360, 30);
        
        jlAno.setBounds(10, 90, 90, 30);
        jtAno.setBounds(80, 90, 360, 30);
        
        jbSalvar.setBounds(100, 140, 80, 30);
        jbSair.setBounds(200, 140, 80, 30);

        add(jlAutor);
        add(jtAutor);
        
        add(jlTitulo);
        add(jtTitulo);
        
        add(jlAno);
        add(jtAno);
        
        add(jbSalvar);
        add(jbSair);
    
    }
    
    private void acoesComponentes(){
        jbSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean confirmacao = DadosLivro.
                                                editar(
                                                jtAutor.getText(),
                                                jtTitulo.getText(),
                                                jtAno.getText(),
                                                livroPraSerEditado
                                                );
                //salvar
                if(confirmacao){
                    JOptionPane.showMessageDialog(rootPane, "Salvo com sucesso");
                    Tabela.atualizarTabela();
                    dispose();
                }
                else JOptionPane.showMessageDialog(rootPane, "Livro com o mesmo titulo ja cadastrado");
                
    
            }
        });
        
        jbSair.addActionListener((e -> {
           dispose(); 
        }));
    }
    
}

