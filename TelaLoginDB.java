package login;

import java.awt.*;
import javax.swing.*;

import ProjetoElétrica.TelaPrincipal;
import ProjetoElétrica.src.com.dao.UsuarioDAO;

public class TelaLoginDB extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel painelFundo;
    private JLabel lbMensagem, lbTitulo;
    private JTextField txUsuario;
    private JPasswordField txSenha;
    private JButton btEntrar, btSair;
    private UsuarioDAO dao;

    public TelaLoginDB() {
        super("Login - Sistema de Vendas");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        dao = new UsuarioDAO();

        // ----------------- Painel de Fundo -----------------
        painelFundo = new JPanel();
        painelFundo.setLayout(null);
        painelFundo.setBackground(new Color(45, 62, 80)); // azul escuro moderno
        getContentPane().add(painelFundo);

        // ----------------- Título -----------------
        lbTitulo = new JLabel("Sistema de Vendas");
        lbTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lbTitulo.setForeground(Color.WHITE);
        lbTitulo.setBounds(100, 10, 300, 30);
        painelFundo.add(lbTitulo);

        criarLabel("Usuário:", 50, 70);
        criarLabel("Senha:", 50, 120);

        // ----------------- Campos de texto -----------------
        txUsuario = criarTextField(150, 70);
        txSenha = criarPasswordField(150, 120);

        // ----------------- Mensagem -----------------
        lbMensagem = new JLabel("");
        lbMensagem.setBounds(50, 170, 350, 25);
        lbMensagem.setForeground(Color.ORANGE);
        lbMensagem.setFont(new Font("Segoe UI", Font.BOLD, 12));
        painelFundo.add(lbMensagem);

        // ----------------- Botões -----------------
        btEntrar = criarBotao("Entrar", 50, 200, new Color(0, 150, 136), Color.WHITE);
        btSair = criarBotao("Sair", 220, 200, new Color(220, 20, 60), Color.WHITE);

        btEntrar.addActionListener(e -> fazerLogin());
        btSair.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private JLabel criarLabel(String texto, int x, int y) {
        JLabel lb = new JLabel(texto);
        lb.setBounds(x, y, 100, 25);
        lb.setForeground(Color.WHITE);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 14));
        painelFundo.add(lb);
        return lb;
    }

    private JTextField criarTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 200, 25);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelFundo.add(tf);
        return tf;
    }

    private JPasswordField criarPasswordField(int x, int y) {
        JPasswordField pf = new JPasswordField();
        pf.setBounds(x, y, 200, 25);
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelFundo.add(pf);
        return pf;
    }

    private JButton criarBotao(String texto, int x, int y, Color bg, Color fg) {
        JButton bt = new JButton(texto);
        bt.setBounds(x, y, 130, 30);
        bt.setBackground(bg);
        bt.setForeground(fg);
        bt.setFont(new Font("Segoe UI", Font.BOLD, 14));
        painelFundo.add(bt);
        return bt;
    }

    private void fazerLogin() {
        String usuario = txUsuario.getText();
        String senha = new String(txSenha.getPassword());

        if (dao.autenticar(usuario, senha)) {
            new TelaPrincipal().setVisible(true);
            dispose();
        } else {
            lbMensagem.setText("Usuário ou senha incorretos!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLoginDB());
    }
}
