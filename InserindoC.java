package ProjetoElétrica.src.com.produtos.acoes;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ClientesDAO;
import ProjetoElétrica.src.com.entities.Clientes;

public class InserindoC extends JFrame {

    private JTextField txNome, txTelefone, txRua, txNumero, txBairro, txComplemento;
    private DefaultTableModel modelo;

    public InserindoC(DefaultTableModel modelo) {
        super("Cadastrar Cliente");
        this.modelo = modelo;
        setSize(450, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel painel = new JPanel();
        painel.setLayout(null);
        painel.setBackground(new Color(230, 230, 250));

        Font lbFont = new Font("Arial", Font.BOLD, 14);
        Font tfFont = new Font("Arial", Font.PLAIN, 14);

        JLabel lbNome = new JLabel("Nome:"); lbNome.setFont(lbFont); lbNome.setBounds(20, 20, 120, 25);
        txNome = new JTextField(); txNome.setFont(tfFont); txNome.setBounds(150, 20, 240, 25);

        JLabel lbTelefone = new JLabel("Telefone:"); lbTelefone.setFont(lbFont); lbTelefone.setBounds(20, 60, 120, 25);
        txTelefone = new JTextField(); txTelefone.setFont(tfFont); txTelefone.setBounds(150, 60, 240, 25);

        JLabel lbRua = new JLabel("Rua:"); lbRua.setFont(lbFont); lbRua.setBounds(20, 100, 120, 25);
        txRua = new JTextField(); txRua.setFont(tfFont); txRua.setBounds(150, 100, 240, 25);

        JLabel lbNumero = new JLabel("Número:"); lbNumero.setFont(lbFont); lbNumero.setBounds(20, 140, 120, 25);
        txNumero = new JTextField(); txNumero.setFont(tfFont); txNumero.setBounds(150, 140, 240, 25);

        JLabel lbBairro = new JLabel("Bairro:"); lbBairro.setFont(lbFont); lbBairro.setBounds(20, 180, 120, 25);
        txBairro = new JTextField(); txBairro.setFont(tfFont); txBairro.setBounds(150, 180, 240, 25);

        JLabel lbComplemento = new JLabel("Complemento:"); lbComplemento.setFont(lbFont); lbComplemento.setBounds(20, 220, 120, 25);
        txComplemento = new JTextField(); txComplemento.setFont(tfFont); txComplemento.setBounds(150, 220, 240, 25);

        JButton btSalvar = new JButton("Salvar"); btSalvar.setBounds(50, 260, 120, 30);
        btSalvar.setBackground(new Color(0,120,215)); btSalvar.setForeground(Color.WHITE);
        btSalvar.addActionListener(e -> salvarCliente());

        JButton btLimpar = new JButton("Limpar"); btLimpar.setBounds(250, 260, 120, 30);
        btLimpar.setBackground(new Color(220,20,60)); btLimpar.setForeground(Color.WHITE);
        btLimpar.addActionListener(e -> limparCampos());

        painel.add(lbNome); painel.add(txNome);
        painel.add(lbTelefone); painel.add(txTelefone);
        painel.add(lbRua); painel.add(txRua);
        painel.add(lbNumero); painel.add(txNumero);
        painel.add(lbBairro); painel.add(txBairro);
        painel.add(lbComplemento); painel.add(txComplemento);
        painel.add(btSalvar); painel.add(btLimpar);

        add(painel);
    }

    private void salvarCliente() {
        if(txNome.getText().trim().isEmpty() || txTelefone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome e Telefone são obrigatórios!");
            return;
        }

        Clientes c = new Clientes();
        c.setNome(txNome.getText());
        c.setTelefone(txTelefone.getText());
        c.setRua(txRua.getText());
        c.setNumero(txNumero.getText());
        c.setBairro(txBairro.getText());
        c.setComplemento(txComplemento.getText());

        try {
            ClientesDAO dao = new ClientesDAO();
            dao.inserir(c);
            modelo.addRow(new Object[]{c.getId(), c.getNome(), c.getTelefone(), c.getRua(),
                    c.getNumero(), c.getBairro(), c.getComplemento()});
            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");
            limparCampos();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar cliente: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        txNome.setText(""); txTelefone.setText(""); txRua.setText("");
        txNumero.setText(""); txBairro.setText(""); txComplemento.setText("");
    }
}
