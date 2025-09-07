package ProjetoElétrica.src.com.produtos.acoes;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ProdutoDAO;

public class ExcluirP extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tabela;
    private DefaultTableModel modelo;

    public ExcluirP(DefaultTableModel modelo) {
        super("Excluir Produto");
        this.modelo = modelo;

        setSize(740, 478);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);

        JButton btExcluir = new JButton("Excluir");
        btExcluir.setBackground(new Color(220, 20, 60));
        btExcluir.setForeground(Color.WHITE);
        btExcluir.addActionListener(e -> excluirProduto());

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(btExcluir);

        JPanel painelFundo = new JPanel(new BorderLayout());
        painelFundo.add(scroll, BorderLayout.CENTER);
        painelFundo.add(painelBotoes, BorderLayout.SOUTH);

        add(painelFundo);
    }

    private void excluirProduto() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada >= 0) {
            int idProduto = (int) tabela.getValueAt(linhaSelecionada, 0);
            ProdutoDAO dao = new ProdutoDAO();
            dao.remover(idProduto);
            modelo.removeRow(linhaSelecionada);
            JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma linha para excluir!");
        }
    }
}
