package ProjetoElétrica.src.com.produtos.acoes;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ProdutoDAO;
import ProjetoElétrica.src.com.entities.Produtos;

public class InserindoP extends JFrame {

    private JTextField txProduto, txQuantidade, txPreco, txPrecoSaida;
    private DefaultTableModel modelo;

    public InserindoP(DefaultTableModel modelo) {
        super("Cadastrar Produto");
        this.modelo = modelo;
        setSize(450, 300);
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

        JLabel lbProduto = new JLabel("Produto:"); lbProduto.setFont(lbFont); lbProduto.setBounds(20,20,120,25);
        txProduto = new JTextField(); txProduto.setFont(tfFont); txProduto.setBounds(150,20,240,25);

        JLabel lbQuantidade = new JLabel("Quantidade:"); lbQuantidade.setFont(lbFont); lbQuantidade.setBounds(20,60,120,25);
        txQuantidade = new JTextField(); txQuantidade.setFont(tfFont); txQuantidade.setBounds(150,60,240,25);

        JLabel lbPreco = new JLabel("Preço/Produto:"); lbPreco.setFont(lbFont); lbPreco.setBounds(20,100,120,25);
        txPreco = new JTextField(); txPreco.setFont(tfFont); txPreco.setBounds(150,100,240,25);

        JLabel lbPrecoSaida = new JLabel("Preço/Venda:"); lbPrecoSaida.setFont(lbFont); lbPrecoSaida.setBounds(20,140,120,25);
        txPrecoSaida = new JTextField(); txPrecoSaida.setFont(tfFont); txPrecoSaida.setBounds(150,140,240,25);

        JButton btSalvar = new JButton("Salvar"); btSalvar.setBounds(50,200,120,30);
        btSalvar.setBackground(new Color(0,120,215)); btSalvar.setForeground(Color.WHITE);
        btSalvar.addActionListener(e -> salvarProduto());

        JButton btLimpar = new JButton("Limpar"); btLimpar.setBounds(250,200,120,30);
        btLimpar.setBackground(new Color(220,20,60)); btLimpar.setForeground(Color.WHITE);
        btLimpar.addActionListener(e -> limparCampos());

        painel.add(lbProduto); painel.add(txProduto);
        painel.add(lbQuantidade); painel.add(txQuantidade);
        painel.add(lbPreco); painel.add(txPreco);
        painel.add(lbPrecoSaida); painel.add(txPrecoSaida);
        painel.add(btSalvar); painel.add(btLimpar);

        add(painel);
    }

    private void salvarProduto() {
        if(txProduto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome do produto é obrigatório!");
            return;
        }

        try {
            Produtos p = new Produtos();
            p.setProduto(txProduto.getText());
            p.setQuantidade(Integer.parseInt(txQuantidade.getText()));
            p.setPreco(Double.parseDouble(txPreco.getText()));
            p.setPrecoSaida(Double.parseDouble(txPrecoSaida.getText()));

            ProdutoDAO dao = new ProdutoDAO();
            dao.inserir(p);
            modelo.addRow(new Object[]{p.getId(), p.getProduto(), p.getQuantidade(),
                    p.getPreco(), p.getPrecoSaida(), p.getTotalSaida(), p.getTotalEntrada()});
            JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
            limparCampos();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar produto: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        txProduto.setText(""); txQuantidade.setText(""); txPreco.setText(""); txPrecoSaida.setText("");
    }
}
