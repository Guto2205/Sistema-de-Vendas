package ProjetoElétrica.src.com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import ProjetoElétrica.src.com.conexao.ConexaoBanco;
import ProjetoElétrica.src.com.entities.Produtos;

public class ProdutoDAO {

    public void inserir(Produtos p) {
        String sql = "INSERT INTO produtos (produto, quantidade, preco, preco_saida) VALUES (?,?,?,?)";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, p.getProduto());
            pst.setInt(2, p.getQuantidade());
            pst.setDouble(3, p.getPreco());
            pst.setDouble(4, p.getPrecoSaida());
            pst.executeUpdate();
            ResultSet rs = pst.getGeneratedKeys();
            if(rs.next()) {
                p.setId(rs.getInt(1));
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir produto: " + e.getMessage());
        }
    }

    public void atualizar(Produtos p) {
        String sql = "UPDATE produtos SET produto=?, quantidade=?, preco=?, preco_saida=? WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, p.getProduto());
            pst.setInt(2, p.getQuantidade());
            pst.setDouble(3, p.getPreco());
            pst.setDouble(4, p.getPrecoSaida());
            pst.setInt(5, p.getId());

            pst.executeUpdate();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar produto: " + e.getMessage());
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM produtos WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao remover produto: " + e.getMessage());
        }
    }

    public Produtos getProdutoById(int id) {
        String sql = "SELECT * FROM produtos WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                Produtos p = new Produtos();
                p.setId(rs.getInt("id"));
                p.setProduto(rs.getString("produto"));
                p.setQuantidade(rs.getInt("quantidade"));
                p.setPreco(rs.getDouble("preco"));
                p.setPrecoSaida(rs.getDouble("preco_saida"));
                p.setTotalSaida(rs.getDouble("total_saida"));
                p.setTotalEntrada(rs.getDouble("total_entrada"));
                return p;
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar produto: " + e.getMessage());
        }
        return null;
    }

    public List<Produtos> getProdutos() {
        List<Produtos> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while(rs.next()) {
                Produtos p = new Produtos();
                p.setId(rs.getInt("id"));
                p.setProduto(rs.getString("produto"));
                p.setQuantidade(rs.getInt("quantidade"));
                p.setPreco(rs.getDouble("preco"));
                p.setPrecoSaida(rs.getDouble("preco_saida"));
                p.setTotalSaida(rs.getDouble("total_saida"));
                p.setTotalEntrada(rs.getDouble("total_entrada"));
                lista.add(p);
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + e.getMessage());
        }
        return lista;
    }
    
    
}
