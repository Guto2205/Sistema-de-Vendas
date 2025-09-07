package ProjetoElétrica.src.com.dao;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

import ProjetoElétrica.src.com.conexao.ConexaoBanco;
import ProjetoElétrica.src.com.entities.Clientes;

public class ClientesDAO {

    public void inserir(Clientes c) {
        String sql = "INSERT INTO clientes (nome, telefone, rua, numero, bairro, complemento) VALUES (?,?,?,?,?,?)";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, c.getNome());
            pst.setString(2, c.getTelefone());
            pst.setString(3, c.getRua());
            pst.setString(4, c.getNumero());
            pst.setString(5, c.getBairro());
            pst.setString(6, c.getComplemento());

            pst.executeUpdate();
            ResultSet rs = pst.getGeneratedKeys();
            if(rs.next()) {
                c.setId(rs.getInt(1));
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir cliente: " + e.getMessage());
        }
    }

    public void atualizar(Clientes c) {
        String sql = "UPDATE clientes SET nome=?, telefone=?, rua=?, numero=?, bairro=?, complemento=? WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, c.getNome());
            pst.setString(2, c.getTelefone());
            pst.setString(3, c.getRua());
            pst.setString(4, c.getNumero());
            pst.setString(5, c.getBairro());
            pst.setString(6, c.getComplemento());
            pst.setInt(7, c.getId());

            pst.executeUpdate();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao atualizar cliente: " + e.getMessage());
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM clientes WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao remover cliente: " + e.getMessage());
        }
    }

    public Clientes getClienteById(int id) {
        String sql = "SELECT * FROM clientes WHERE id=?";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                Clientes c = new Clientes();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setTelefone(rs.getString("telefone"));
                c.setRua(rs.getString("rua"));
                c.setNumero(rs.getString("numero"));
                c.setBairro(rs.getString("bairro"));
                c.setComplemento(rs.getString("complemento"));
                return c;
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar cliente: " + e.getMessage());
        }
        return null;
    }

    public List<Clientes> getClientes() {
        List<Clientes> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while(rs.next()) {
                Clientes c = new Clientes();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setTelefone(rs.getString("telefone"));
                c.setRua(rs.getString("rua"));
                c.setNumero(rs.getString("numero"));
                c.setBairro(rs.getString("bairro"));
                c.setComplemento(rs.getString("complemento"));
                lista.add(c);
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar clientes: " + e.getMessage());
        }
        return lista;
    }
}
