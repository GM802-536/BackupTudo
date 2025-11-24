
package view;

import com.sun.jdi.InvalidTypeException;
import conexao.ConexaoJDBC;
import controller.VeiculoController;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import model.Veiculo;

public class TelaPrincipal extends javax.swing.JFrame {
    VeiculoController c = new VeiculoController();
    private TabelaVeiculo tabelaVeiculos;

    public TelaPrincipal() {
        initComponents();
        tabelaVeiculos = new TabelaVeiculo(c.listar());
        JScrollPane sp = new JScrollPane(tabelaVeiculos);
        jPanel1.add(sp);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0));
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButtonDel = new javax.swing.JButton();
        jButtonArquivo = new javax.swing.JButton();
        jButtonArquivo1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jTextFieldName = new javax.swing.JTextField();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 32767));
        jTextFieldMarca = new javax.swing.JTextField();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 32767));
        jTextFieldCor = new javax.swing.JTextField();
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 32767));
        jTextFieldKm = new javax.swing.JTextField();
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 32767));
        jTextFieldValor = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15));
        jPanel1.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        jPanel3.setToolTipText("");
        jPanel3.setPreferredSize(new java.awt.Dimension(635, 125));
        java.awt.FlowLayout flowLayout1 = new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 35, 28);
        flowLayout1.setAlignOnBaseline(true);
        jPanel3.setLayout(flowLayout1);

        jButton1.setText("Salvar");
        jButton1.setToolTipText("");
        jButton1.setMaximumSize(new java.awt.Dimension(800, 800));
        jButton1.setPreferredSize(new java.awt.Dimension(80, 69));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1);

        jButton3.setText("Atualizar");
        jButton3.setToolTipText("");
        jButton3.setMaximumSize(new java.awt.Dimension(800, 800));
        jButton3.setPreferredSize(new java.awt.Dimension(80, 69));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3);

        jButtonDel.setText("Deletar");
        jButtonDel.setToolTipText("");
        jButtonDel.setMaximumSize(new java.awt.Dimension(800, 800));
        jButtonDel.setPreferredSize(new java.awt.Dimension(80, 69));
        jButtonDel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDelActionPerformed(evt);
            }
        });
        jPanel3.add(jButtonDel);

        jButtonArquivo.setText("Arquivo");
        jButtonArquivo.setToolTipText("");
        jButtonArquivo.setMaximumSize(new java.awt.Dimension(800, 800));
        jButtonArquivo.setPreferredSize(new java.awt.Dimension(80, 69));
        jButtonArquivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonArquivoActionPerformed(evt);
            }
        });
        jPanel3.add(jButtonArquivo);

        jButtonArquivo1.setText("Criar arquivo");
        jButtonArquivo1.setToolTipText("");
        jButtonArquivo1.setMaximumSize(new java.awt.Dimension(800, 800));
        jButtonArquivo1.setPreferredSize(new java.awt.Dimension(80, 69));
        jButtonArquivo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonArquivo1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButtonArquivo1);

        getContentPane().add(jPanel3, java.awt.BorderLayout.PAGE_END);

        jPanel5.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        jPanel5.setPreferredSize(new java.awt.Dimension(200, 380));
        jPanel5.setLayout(new javax.swing.BoxLayout(jPanel5, javax.swing.BoxLayout.PAGE_AXIS));

        jTextFieldName.setForeground(java.awt.Color.gray);
        jTextFieldName.setText("Digite o nome...");
        jTextFieldName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextFieldNameFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldNameFocusLost(evt);
            }
        });
        jPanel5.add(jTextFieldName);
        jPanel5.add(filler2);

        jTextFieldMarca.setForeground(java.awt.Color.gray);
        jTextFieldMarca.setText("Digite a marca...");
        jTextFieldMarca.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextFieldMarcaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldMarcaFocusLost(evt);
            }
        });
        jTextFieldMarca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldMarcaActionPerformed(evt);
            }
        });
        jPanel5.add(jTextFieldMarca);
        jPanel5.add(filler3);

        jTextFieldCor.setForeground(java.awt.Color.gray);
        jTextFieldCor.setText("Digite a cor...");
        jTextFieldCor.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextFieldCorFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldCorFocusLost(evt);
            }
        });
        jPanel5.add(jTextFieldCor);
        jPanel5.add(filler4);

        jTextFieldKm.setForeground(java.awt.Color.gray);
        jTextFieldKm.setText("Digite os KMs...");
        jTextFieldKm.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextFieldKmFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldKmFocusLost(evt);
            }
        });
        jTextFieldKm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldKmActionPerformed(evt);
            }
        });
        jTextFieldKm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextFieldKmKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldKmKeyReleased(evt);
            }
        });
        jPanel5.add(jTextFieldKm);
        jPanel5.add(filler5);

        jTextFieldValor.setForeground(java.awt.Color.gray);
        jTextFieldValor.setText("Digite o valor...");
        jTextFieldValor.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextFieldValorFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextFieldValorFocusLost(evt);
            }
        });
        jPanel5.add(jTextFieldValor);

        getContentPane().add(jPanel5, java.awt.BorderLayout.LINE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldKmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldKmActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldKmActionPerformed

    private void jTextFieldNameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldNameFocusGained
        if (jTextFieldName.getText().equals("Digite o nome...")) {
                    jTextFieldName.setText("");
                    jTextFieldName.setForeground(Color.BLACK);
                }
    }//GEN-LAST:event_jTextFieldNameFocusGained

    private void jTextFieldNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldNameFocusLost
        if (jTextFieldName.getText().isEmpty()) {
                    jTextFieldName.setForeground(Color.GRAY);
                    jTextFieldName.setText("Digite o nome...");
                }
    }//GEN-LAST:event_jTextFieldNameFocusLost

    private void jTextFieldMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldMarcaActionPerformed
         
    }//GEN-LAST:event_jTextFieldMarcaActionPerformed

    private void jTextFieldMarcaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldMarcaFocusGained
        if (jTextFieldMarca.getText().equals("Digite a marca...")){
            jTextFieldMarca.setText("");
            jTextFieldMarca.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_jTextFieldMarcaFocusGained

    private void jTextFieldMarcaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldMarcaFocusLost
        if (jTextFieldMarca.getText().isEmpty()){
            jTextFieldMarca.setText("Digite a marca...");
            jTextFieldMarca.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_jTextFieldMarcaFocusLost

    private void jTextFieldCorFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldCorFocusGained
        if (jTextFieldCor.getText().equals("Digite a cor...")){
            jTextFieldCor.setText("");
            jTextFieldCor.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_jTextFieldCorFocusGained

    private void jTextFieldCorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldCorFocusLost
        if(jTextFieldCor.getText().isEmpty()){
            jTextFieldCor.setText("Digite a cor...");
            jTextFieldCor.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_jTextFieldCorFocusLost

    private void jTextFieldKmFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldKmFocusGained
        if (jTextFieldKm.getText().equals("Digite os KMs...")){
            jTextFieldKm.setText("");
            jTextFieldKm.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_jTextFieldKmFocusGained

    private void jTextFieldKmFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldKmFocusLost
        if (jTextFieldKm.getText().isEmpty()){
            jTextFieldKm.setText("Digite os KMs...");
            jTextFieldKm.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_jTextFieldKmFocusLost

    private void jTextFieldValorFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldValorFocusGained
        if (jTextFieldValor.getText().equals("Digite o valor...")){
            jTextFieldValor.setText("");
            jTextFieldValor.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_jTextFieldValorFocusGained

    private void jTextFieldValorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextFieldValorFocusLost
        if (jTextFieldValor.getText().isEmpty()){
            jTextFieldValor.setText("Digite o valor...");
            jTextFieldValor.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_jTextFieldValorFocusLost

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        cadastrar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextFieldKmKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldKmKeyPressed
        
    }//GEN-LAST:event_jTextFieldKmKeyPressed

    private void jTextFieldKmKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldKmKeyReleased
        
    }//GEN-LAST:event_jTextFieldKmKeyReleased

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        tabelaVeiculos.attTabela(c.listar());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButtonDelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDelActionPerformed
        try{
            deletar();           
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonDelActionPerformed

    private void jButtonArquivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonArquivoActionPerformed
        cadastrarComArquivo();
        tabelaVeiculos.attTabela(c.listar());
    }//GEN-LAST:event_jButtonArquivoActionPerformed

    private void jButtonArquivo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonArquivo1ActionPerformed
        JFileChooser filechooser = new JFileChooser();
        filechooser.setDialogTitle("Salvar arquivo");
        
        if(filechooser.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
            File arquivo = filechooser.getSelectedFile();
            try {
                c.salvarArquivo(arquivo,"oi man lol");
            } catch (IOException ex) {
                Logger.getLogger(TelaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButtonArquivo1ActionPerformed

    public void cadastrar(){
        try{ 
            Veiculo v = new Veiculo(
                jTextFieldName.getText(),
                jTextFieldMarca.getText(),
                jTextFieldCor.getText(),
                Double.valueOf(jTextFieldKm.getText()),
                Double.valueOf(jTextFieldValor.getText())
            );
            if(c.inserir(v)){
                JOptionPane.showMessageDialog(null, "Cadastrado");
                tabelaVeiculos.inserir(v);                
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Preencha os campos adequadamente");
        } 
    }
    
    public void deletar(){  
        int id=c.listar().get(tabelaVeiculos.getSelectedRow()).getId();
        tabelaVeiculos.deletar(tabelaVeiculos.getSelectedRow());
        c.deletar(id);
    }
    
    public void cadastrarComArquivo(){
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Abrir arquivo");
        
        if(fileChooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
            File arquivo = fileChooser.getSelectedFile();
            
            try{
                c.cadastrarComArquivo(arquivo);
            }catch(Exception e){
                
            }
        }
    }
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaPrincipal().setVisible(true);
                ConexaoJDBC con = new ConexaoJDBC();
                try {
                    con.conectar();
                } catch (SQLException ex) {
                    Logger.getLogger(TelaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private javax.swing.Box.Filler filler5;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButtonArquivo;
    private javax.swing.JButton jButtonArquivo1;
    private javax.swing.JButton jButtonDel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextField jTextFieldCor;
    private javax.swing.JTextField jTextFieldKm;
    private javax.swing.JTextField jTextFieldMarca;
    private javax.swing.JTextField jTextFieldName;
    private javax.swing.JTextField jTextFieldValor;
    // End of variables declaration//GEN-END:variables
}
