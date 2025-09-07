package ProjetoElétrica.src.com.produtos.acoes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ClientesDAO;
import ProjetoElétrica.src.com.entities.Clientes;

public class ListarC extends JFrame {

    private static final long serialVersionUID = 1L;
    private static DefaultTableModel modelo = new DefaultTableModel();

    public ListarC() {
        super("Lista de Clientes");
        setSize(740, 478);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll);

        modelo.addColumn("Id");
        modelo.addColumn("Nome");
        modelo.addColumn("Telefone");
        modelo.addColumn("Rua");
        modelo.addColumn("Número");
        modelo.addColumn("Bairro");
        modelo.addColumn("Complemento");

        pesquisar();

        setVisible(true);
    }

    public static void pesquisar() {
        modelo.setRowCount(0);
        ClientesDAO dao = new ClientesDAO();
        for(Clientes c : dao.getClientes()) {
            modelo.addRow(new Object[]{
                c.getId(), c.getNome(), c.getTelefone(),
                c.getRua(), c.getNumero(), c.getBairro(), c.getComplemento()
            });
        }
    }

    public static DefaultTableModel getModelo() {
        return modelo;
    }
}
