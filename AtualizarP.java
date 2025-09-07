package ProjetoElétrica.src.com.produtos.acoes;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ProdutoDAO;
import ProjetoElétrica.src.com.entities.Produtos;

public class AtualizarP extends JFrame {

    private JTextField txProduto, txQuantidade, txPreco, txPrecoSaida;
    private DefaultTableModel modelo;
    private int id;

    public AtualizarP(DefaultTableModel modelo, int id) {
        super("Atualizar Produto");
        this.modelo = modelo;
        this.id = id;
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        carregarDados();
        setVisible(true);
    }

    private void initComponents() {
        JPanel painel = new JPanel();
        painel.setLayout(null);
        painel.setBackground(new Color(230,230,250));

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

        JButton btSalvar = new JButton("Atualizar"); btSalvar.setBounds(150,200,120,30);
        btSalvar.setBackground(new Color(0,120,215)); btSalvar.setForeground(Color.WHITE);
        btSalvar.addActionListener(e -> atualizarProduto());

        painel.add(lbProduto); painel.add(txProduto);
        painel.add(lbQuantidade); painel.add(txQuantidade);
        painel.add(lbPreco); painel.add(txPreco);
        painel.add(lbPrecoSaida); painel.add(txPrecoSaida);
        painel.add(btSalvar);

        add(painel);
    }

    private void carregarDados() {
        ProdutoDAO dao = new ProdutoDAO();
        Produtos p = dao.getProdutoById(id);
        if(p != null) {
            txProduto.setText(p.getProduto());
            txQuantidade.setText(String.valueOf(p.getQuantidade()));
            txPreco.setText(String.valueOf(p.getPreco()));
            txPrecoSaida.setText(String.valueOf(p.getPrecoSaida()));
        }
    }

    private void atualizarProduto() {
        try {
            Produtos p = new Produtos();
            p.setId(id);
            p.setProduto(txProduto.getText());
            p.setQuantidade(Integer.parseInt(txQuantidade.getText()));
            p.setPreco(Double.parseDouble(txPreco.getText()));
            p.setPrecoSaida(Double.parseDouble(txPrecoSaida.getText()));

            ProdutoDAO dao = new ProdutoDAO();
            dao.atualizar(p);

            // Atualiza a tabela principal
            for(int i=0; i<modelo.getRowCount(); i++) {
                if((int)modelo.getValueAt(i,0) == id) {
                    modelo.setValueAt(p.getProduto(), i, 1);
                    modelo.setValueAt(p.getQuantidade(), i, 2);
                    modelo.setValueAt(p.getPreco(), i, 3);
                    modelo.setValueAt(p.getPrecoSaida(), i, 4);
                    modelo.setValueAt(p.getTotalSaida(), i, 5);
                    modelo.setValueAt(p.getTotalEntrada(), i, 6);
                    break;
                }
            }

            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
            dispose();
        } catch(Exception ex) {
           

            JOptionPane.showMessageDialog(this, "Erro ao atualizar produto: " + ex.getMessage());
        }
    }
}
