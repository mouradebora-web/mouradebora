package dao;

import model.Equipamento;
import model.Laboratorio;
import util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDao {

    public boolean inserir(Equipamento equipamento) {
        String sql = "INSERT INTO equipamento (patrimonio, descricao, fabricante, laboratorio_id) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {
            statement.setString(1, equipamento.getPatrimonio());
            statement.setString(2, equipamento.getDescricao());
            statement.setString(3, equipamento.getFabricante());
            statement.setInt(4, equipamento.getLaboratorio().getId());

            int linhasAfetadas = statement.executeUpdate();

            if (linhasAfetadas > 0) {
                try (ResultSet chaves = statement.getGeneratedKeys()) {
                    if (chaves.next()) {
                        equipamento.setId(chaves.getInt(1));
                    }
                }
            }

            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar equipamento: " + e.getMessage());
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM equipamento WHERE id=?";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            statement.setInt(1, id);
            int linhasAfetadas = statement.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao excluir equipamento: " + e.getMessage());
            return false;
        }
    }

    public boolean existePatrimonio(String patrimonio) {
        String sql = "SELECT id FROM equipamento WHERE patrimonio=?";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            statement.setString(1, patrimonio);

            ResultSet resultSet = statement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {
            System.out.println("Erro ao verificar patrimonio: " + e.getMessage());
        }

        return false;
    }

    public boolean existeEquipamentoNoLaboratorio(int laboratorioId) {
        String sql = "SELECT id FROM equipamento WHERE laboratorio_id=?";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            statement.setInt(1, laboratorioId);

            ResultSet resultSet = statement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {
            System.out.println("Erro ao verificar equipamentos do laboratorio: " + e.getMessage());
        }

        return false;
    }

    public List<Equipamento> listarTodos() {
        List<Equipamento> lista = new ArrayList<Equipamento>();
        String sql = "SELECT e.id, e.patrimonio, e.descricao, e.fabricante, "
                + "l.id AS laboratorio_id, l.nome AS laboratorio_nome, l.bloco, l.capacidade "
                + "FROM equipamento e "
                + "INNER JOIN laboratorio l ON e.laboratorio_id = l.id "
                + "ORDER BY e.id";

        try (
                Connection conn = Conexao.getConnection();
                PreparedStatement statement = conn.prepareStatement(sql)
        ) {
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Laboratorio laboratorio = new Laboratorio();
                laboratorio.setId(resultSet.getInt("laboratorio_id"));
                laboratorio.setNome(resultSet.getString("laboratorio_nome"));
                laboratorio.setBloco(resultSet.getString("bloco"));
                laboratorio.setCapacidade(resultSet.getInt("capacidade"));

                Equipamento equipamento = new Equipamento();
                equipamento.setId(resultSet.getInt("id"));
                equipamento.setPatrimonio(resultSet.getString("patrimonio"));
                equipamento.setDescricao(resultSet.getString("descricao"));
                equipamento.setFabricante(resultSet.getString("fabricante"));
                equipamento.setLaboratorio(laboratorio);

                lista.add(equipamento);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar equipamentos: " + e.getMessage());
        }

        return lista;
    }
}