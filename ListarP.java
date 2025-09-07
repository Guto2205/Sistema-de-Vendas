package ProjetoElétrica.src.com.produtos.acoes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ProdutoDAO;
import ProjetoElétrica.src.com.entities.Produtos;

public class ListarP extends JFrame {

    private static final long serialVersionUID = 1L;
    private static DefaultTableModel modelo = new DefaultTableModel();

    public ListarP() {
        super("Lista de Produtos");
        setSize(740, 478);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll);

        modelo.addColumn("Id");
        modelo.addColumn("Produto");
        modelo.addColumn("Quantidade");
        modelo.addColumn("Preço/Produto");
        modelo.addColumn("Preço/Venda");
        modelo.addColumn("Total/Saída");
        modelo.addColumn("Total/Estoque");

        pesquisar();

        setVisible(true);
    }

    public static void pesquisar() {
        modelo.setRowCount(0);
        ProdutoDAO dao = new ProdutoDAO();
        for(Produtos p : dao.getProdutos()) {
            modelo.addRow(new Object[]{
                p.getId(), p.getProduto(), p.getQuantidade(),
                p.getPreco(), p.getPrecoSaida(), p.getTotalSaida(), p.getTotalEntrada()
            });
        }
    }

    public static DefaultTableModel getModelo() {
        return modelo;
    }
}
