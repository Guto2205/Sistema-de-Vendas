package ProjetoElétrica.src.com.produtos.acoes;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import ProjetoElétrica.src.com.dao.ClientesDAO;

public class ExcluirC extends JFrame {

    private static final long serialVersionUID = 1L;
    private DefaultTableModel modelo;
    private JTable tabela;
    private JButton btExcluir;
    private JPanel painelFundo;

    public ExcluirC(DefaultTableModel md) {
        super("Excluir Cliente");
        this.modelo = md;

        setIconImage(Toolkit.getDefaultToolkit().getImage(
            "C:\\Users\\Augus\\OneDrive\\Documentos\\Projetos-Eclipse\\ProjetoGeovane\\imagens\\render caixa de ferramentas.png"));

        criarJanela();
        setLocationRelativeTo(null);
    }

    private void criarJanela() {
        painelFundo = new JPanel();
        painelFundo.setLayout(new BorderLayout());
        painelFundo.setBackground(new Color(230, 230, 250));

        tabela = new JTable(modelo);
        tabela.setFont(new Font("Arial", Font.PLAIN, 14));
        tabela.setRowHeight(25);

        JScrollPane barraRolagem = new JScrollPane(tabela);
        painelFundo.add(barraRolagem, BorderLayout.CENTER);

        btExcluir = new JButton("Excluir");
        btExcluir.setFont(new Font("Arial", Font.BOLD, 14));
        btExcluir.setBackground(new Color(220, 20, 60));
        btExcluir.setForeground(Color.WHITE);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setOpaque(false);
        painelBotoes.add(btExcluir);

        painelFundo.add(painelBotoes, BorderLayout.SOUTH);

        getContentPane().add(painelFundo);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(740, 400);
        setVisible(true);

        btExcluir.addActionListener(e -> excluirCliente());
    }

    private void excluirCliente() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente para excluir!");
            return;
        }

        int idCliente = (int) tabela.getValueAt(linhaSelecionada, 0);
        String nome = (String) tabela.getValueAt(linhaSelecionada, 1);

        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o cliente \"" + nome + "\"?",
                "Confirmação", JOptionPane.YES_NO_OPTION);

        if (opcao == JOptionPane.YES_OPTION) {
            ClientesDAO dao = new ClientesDAO();
            dao.remover(idCliente);
            modelo.removeRow(linhaSelecionada);
            JOptionPane.showMessageDialog(this, "Cliente excluído com sucesso!");
        }
    }
}
