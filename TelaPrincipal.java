package ProjetoElétrica;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import ProjetoElétrica.src.com.dao.ClientesDAO;
import ProjetoElétrica.src.com.dao.ProdutoDAO;
import ProjetoElétrica.src.com.entities.Clientes;
import ProjetoElétrica.src.com.entities.Produtos;
import ProjetoElétrica.src.com.produtos.acoes.AtualizarC;
import ProjetoElétrica.src.com.produtos.acoes.AtualizarP;
import ProjetoElétrica.src.com.produtos.acoes.InserindoC;
import ProjetoElétrica.src.com.produtos.acoes.InserindoP;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tabelaClientes, tabelaProdutos;
    private DefaultTableModel modeloClientes, modeloProdutos;

    public TelaPrincipal() {
        super("Sistema de Vendas - Tela Principal");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ---------------- Painel de fundo com imagem ----------------
        JPanel painelFundo = new JPanel() {
            private Image imagem = new ImageIcon("C:\\Users\\Guto\\eclipse-workspace\\Oficial\\ControleDeEstoque\\imagens\\tela4.jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagem, 0, 0, getWidth(), getHeight(), this);
            }
        };
        painelFundo.setLayout(new BorderLayout());
        add(painelFundo, BorderLayout.CENTER);

        // ---------------- Painel superior com título ----------------
        JPanel painelTopo = new JPanel();
        painelTopo.setOpaque(false);
        painelTopo.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));

        JLabel lbBemVindo = new JLabel("Bem-vindo ao Sistema de Vendas");
        lbBemVindo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lbBemVindo.setForeground(Color.WHITE);

        painelTopo.add(lbBemVindo);
        painelFundo.add(painelTopo, BorderLayout.NORTH);

        // ---------------- Painel central com JSplitPane ----------------
        JPanel painelCentro = new JPanel(new GridLayout(1, 2, 10, 10));
        painelCentro.setOpaque(false);
        painelCentro.setBorder(new EmptyBorder(10, 10, 10, 10));

        // --- Clientes ---
        modeloClientes = new DefaultTableModel();
        tabelaClientes = new JTable(modeloClientes);
        JScrollPane scrollClientes = new JScrollPane(tabelaClientes);
        scrollClientes.setBorder(BorderFactory.createTitledBorder("Clientes"));
        scrollClientes.setOpaque(false);
        scrollClientes.getViewport().setOpaque(false);

        JPanel painelClientes = new JPanel(new BorderLayout());
        painelClientes.setOpaque(false);
        painelClientes.add(scrollClientes, BorderLayout.CENTER);

        // Menu de contexto para clientes
        JPopupMenu menuClientes = new JPopupMenu();
        JMenuItem atualizarCliente = new JMenuItem("Atualizar Cliente");
        atualizarCliente.addActionListener(e -> atualizarClienteSelecionado());
        JMenuItem excluirCliente = new JMenuItem("Excluir Cliente");
        excluirCliente.addActionListener(e -> excluirCliente());
        menuClientes.add(atualizarCliente);
        menuClientes.add(excluirCliente);
        tabelaClientes.setComponentPopupMenu(menuClientes);

        // --- Produtos ---
        modeloProdutos = new DefaultTableModel();
        tabelaProdutos = new JTable(modeloProdutos);
        JScrollPane scrollProdutos = new JScrollPane(tabelaProdutos);
        scrollProdutos.setBorder(BorderFactory.createTitledBorder("Produtos"));
        scrollProdutos.setOpaque(false);
        scrollProdutos.getViewport().setOpaque(false);

        JPanel painelProdutos = new JPanel(new BorderLayout());
        painelProdutos.setOpaque(false);
        painelProdutos.add(scrollProdutos, BorderLayout.CENTER);

        // Menu de contexto para produtos
        JPopupMenu menuProdutos = new JPopupMenu();
        JMenuItem atualizarProduto = new JMenuItem("Atualizar Produto");
        atualizarProduto.addActionListener(e -> atualizarProdutoSelecionado());
        JMenuItem excluirProduto = new JMenuItem("Excluir Produto");
        excluirProduto.addActionListener(e -> excluirProduto());
        menuProdutos.add(atualizarProduto);
        menuProdutos.add(excluirProduto);
        tabelaProdutos.setComponentPopupMenu(menuProdutos);

        painelCentro.add(painelClientes);
        painelCentro.add(painelProdutos);

        painelFundo.add(painelCentro, BorderLayout.CENTER);

        // ---------------- Menu principal ----------------
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(45, 62, 80));
        setJMenuBar(menuBar);

        // Menu Cadastro
        JMenu menuCadastro = criarMenu("Cadastro");
        menuCadastro.add(criarMenuItem("Novo Cliente", () -> new InserindoC(modeloClientes).setVisible(true)));
        menuCadastro.add(criarMenuItem("Novo Produto", () -> new InserindoP(modeloProdutos).setVisible(true)));
        menuBar.add(menuCadastro);

        // Menu Relatórios
        JMenu menuRelatorios = criarMenu("Relatórios");
        menuRelatorios.add(criarMenuItem("Relatório de Clientes", () -> JOptionPane.showMessageDialog(this, "Em construção")));
        menuRelatorios.add(criarMenuItem("Relatório de Produtos", () -> JOptionPane.showMessageDialog(this, "Em construção")));
        menuBar.add(menuRelatorios);

        // Menu Sair
        JMenu menuSair = criarMenu("Sair");
        menuSair.add(criarMenuItem("Sair do Sistema", () -> System.exit(0)));
        menuBar.add(menuSair);

        // Carregar dados inicialmente
        carregarClientes();
        carregarProdutos();

        // Melhorias visuais das tabelas
        estilizarTabela(tabelaClientes);
        estilizarTabela(tabelaProdutos);

        setVisible(true);
    }

    private void carregarClientes() {
        modeloClientes.setRowCount(0);
        modeloClientes.setColumnIdentifiers(new String[]{"Id", "Nome", "Telefone", "Rua", "Número", "Bairro", "Complemento"});
        ClientesDAO dao = new ClientesDAO();
        for (Clientes c : dao.getClientes()) {
            modeloClientes.addRow(new Object[]{
                    c.getId(), c.getNome(), c.getTelefone(), c.getRua(),
                    c.getNumero(), c.getBairro(), c.getComplemento()
            });
        }
    }

    private void carregarProdutos() {
        modeloProdutos.setRowCount(0);
        modeloProdutos.setColumnIdentifiers(new String[]{"Id", "Produto", "Quantidade", "Preço/Produto", "Preço/Venda", "Total/Saída", "Total/Estoque"});
        ProdutoDAO dao = new ProdutoDAO();
        for (Produtos p : dao.getProdutos()) {
            modeloProdutos.addRow(new Object[]{
                    p.getId(), p.getProduto(), p.getQuantidade(),
                    p.getPreco(), p.getPrecoSaida(), p.getTotalSaida(), p.getTotalEntrada()
            });
        }
    }

    private void atualizarClienteSelecionado() {
        int linha = tabelaClientes.getSelectedRow();
        if (linha >= 0) {
            int id = (int) modeloClientes.getValueAt(linha, 0);
            new AtualizarC(modeloClientes, id).setVisible(true);
        } else JOptionPane.showMessageDialog(this, "Selecione um cliente para atualizar!");
    }

    private void atualizarProdutoSelecionado() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha >= 0) {
            int id = (int) modeloProdutos.getValueAt(linha, 0);
            new AtualizarP(modeloProdutos, id).setVisible(true);
        } else JOptionPane.showMessageDialog(this, "Selecione um produto para atualizar!");
    }

    private void excluirCliente() {
        int linha = tabelaClientes.getSelectedRow();
        if (linha >= 0) {
            int id = (int) modeloClientes.getValueAt(linha, 0);
            ClientesDAO dao = new ClientesDAO();
            dao.remover(id);
            modeloClientes.removeRow(linha);
            JOptionPane.showMessageDialog(this, "Cliente excluído!");
        }
    }

    private void excluirProduto() {
        int linha = tabelaProdutos.getSelectedRow();
        if (linha >= 0) {
            int id = (int) modeloProdutos.getValueAt(linha, 0);
            ProdutoDAO dao = new ProdutoDAO();
            dao.remover(id);
            modeloProdutos.removeRow(linha);
            JOptionPane.showMessageDialog(this, "Produto excluído!");
        }
    }

    private void estilizarTabela(JTable tabela) {
        tabela.setFillsViewportHeight(true);
        tabela.setRowHeight(25);
        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabela.getTableHeader().setBackground(new Color(0, 120, 215));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        tabela.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBackground(row % 2 == 0 ? new Color(245, 245, 245, 180) : new Color(255, 255, 255, 180));
                setForeground(Color.BLACK);
                return this;
            }
        });
    }

    private JMenu criarMenu(String nome) {
        JMenu menu = new JMenu(nome);
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Segoe UI", Font.BOLD, 16));
        return menu;
    }

    private JMenuItem criarMenuItem(String nome, Runnable acao) {
        JMenuItem item = new JMenuItem(nome);
        item.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        item.addActionListener(e -> acao.run());
        return item;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal());
    }
}
