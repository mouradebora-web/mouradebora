package dao;

import model.Laboratorio;
import util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LaboratorioDao {


    public boolean inserir(Laboratorio laboratorio) {
        String sql = "INSERT INTO laboratorio (nome, bloco, capacidade) VALUES (?, ?, ?)";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            statement.setString(1, laboratorio.getNome());
            statement.setString(2, laboratorio.getBloco());
            statement.setInt(3, laboratorio.getCapacidade());

            int linhasAfetadas = statement.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet chaves = statement.getGeneratedKeys()) {
                    if (chaves.next()) {
                        laboratorio.setId(chaves.getInt(1));
                    }
                }
            }

            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar laboratório: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM laboratorio WHERE id=?";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            statement.setInt(1, id);
            int linhasAfetadas = statement.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir laboratório: " + e.getMessage());
            return false;
        }
    }

    public List<Laboratorio> listarTodos() {
        List<Laboratorio> lista = new ArrayList<Laboratorio>();
        String sql = "SELECT * FROM laboratorio ORDER BY nome";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Laboratorio laboratorio = new Laboratorio();

                laboratorio.setId(resultSet.getInt("id"));
                laboratorio.setNome(resultSet.getString("Nome"));
                laboratorio.setBloco(resultSet.getString("Bloco"));
                laboratorio.setCapacidade(resultSet.getInt("Capacidade"));

                lista.add(laboratorio);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar laboratórios: " + e.getMessage());
        }

        return lista;
    }
}