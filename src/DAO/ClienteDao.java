package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Cliente;
import util.Conexao;

public class ClienteDAO {

    public void salvar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;

        String sql = "INSERT INTO cliente (nome, sobrenome, nome_mae, nome_pai, endereco, cpf, cep, data_nasc) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getSobrenome());
            stmt.setString(3, cliente.getNome_mae());
            stmt.setString(4, cliente.getEndereco());
            stmt.setString(5, cliente.getCep());
            stmt.setString(6, cliente.getCpf());
            stmt.setString(7, cliente.getData_nasc());
            stmt.setString(8, cliente.getNome_pai());
            
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar cliente: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void atualizar(Cliente cliente) {
        Connection conn = null;
        PreparedStatement stmt = null;

        String sql = "UPDATE cliente SET nome = ?, sobrenome = ?, nome_mae = ?, nome_pai = ?, endereco = ?, cpf = ?, cep = ?, data_nasc = ?,  WHERE id = ?";

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getSobrenome());
            stmt.setInt(3, cliente.getId());
            stmt.setString(4, cliente.getNome_mae());
            stmt.setString(5, cliente.getNome_pai());
            stmt.setString(6, cliente.getEndereco());
            stmt.setString(7, cliente.getCep());
            stmt.setString(8, cliente.getCpf());
            stmt.setString(9, cliente.getData_nasc());
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar cliente: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void excluir(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;

        String sql = "DELETE FROM cliente WHERE id = ?";

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir cliente: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<Cliente>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        String sql = "SELECT id, nome, sobrenome, nome_pai, nome_mae, endereco, cep, cpf, data_nasc FROM cliente ORDER BY id DESC";

        try {
            conn = Conexao.conectar();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setSobrenome(rs.getString("sobrenome"));
                cliente.setNome_pai(rs.getString("nome_pai"));
                cliente.setNome_mae(rs.getString("nome_mae"));
                cliente.setEndereco(rs.getString("endereco"));
                cliente.setCep(rs.getInt("cep"));
                cliente.setCpf(rs.getInt("cpf"));
                cliente.setData_nasc(rs.getInt("data_nasc"));
                
                lista.add(cliente);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar clientes: " + e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return lista;
    }
}
    
    
    