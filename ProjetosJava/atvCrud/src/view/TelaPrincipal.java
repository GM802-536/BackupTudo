package view;

import conexoes.CriarTabela;
import controller.VeiculoController;
import model.Veiculo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaPrincipal extends JFrame {

    private VeiculoController controller = new VeiculoController();
    private JTextField txtNome, txtMarca, txtCor, txtKm, txtValor;
    private JTable tabela;

    public TelaPrincipal() {
        setTitle("Cadastro de Veículos");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        JPanel painelForm = new JPanel(new GridLayout(6, 2));
        painelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        painelForm.add(txtMarca);

        painelForm.add(new JLabel("Cor:"));
        txtCor = new JTextField();
        painelForm.add(txtCor);

        painelForm.add(new JLabel("KM:"));
        txtKm = new JTextField();
        painelForm.add(txtKm);

        painelForm.add(new JLabel("Valor:"));
        txtValor = new JTextField();
        painelForm.add(txtValor);

        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.addActionListener(e -> cadastrar());
        painelForm.add(btnCadastrar);

        JButton btnAtualizar = new JButton("Atualizar Tabela");
        btnAtualizar.addActionListener(e -> atualizarTabela());
        painelForm.add(btnAtualizar);

        add(painelForm, BorderLayout.NORTH);

        // Tabela
        tabela = new JTable(new DefaultTableModel(
                new Object[]{"ID", "Nome", "Marca", "Cor", "KM", "Valor"}, 0
        ));
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        atualizarTabela();
        setVisible(true);
    }

    private void cadastrar() {
    try {
        String nome = txtNome.getText();
        String marca = txtMarca.getText();
        String cor = txtCor.getText();
        double km = Double.parseDouble(txtKm.getText());
        double valor = Double.parseDouble(txtValor.getText());

        boolean sucesso = controller.cadastrarVeiculo(nome, marca, cor, km, valor);

        if (sucesso) {
            Veiculo v = controller.getUltimoVeiculo();
            DefaultTableModel model = (DefaultTableModel) tabela.getModel();
            model.addRow(new Object[]{
                v.getId(), v.getNome(), v.getMarca(), v.getCor(), v.getKm(), v.getValor()
            });

            JOptionPane.showMessageDialog(this, "Veículo cadastrado!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar.");
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "KM e Valor devem ser números.");
    }
}

    private void atualizarTabela() {
        List<Veiculo> veiculos = controller.listarVeiculos();
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        model.setRowCount(0); 
        for (Veiculo v : veiculos) {
            model.addRow(new Object[]{
                    v.getId(), v.getNome(), v.getMarca(), v.getCor(), v.getKm(), v.getValor()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaPrincipal::new);
        CriarTabela.criarTabela();  
    }
}

