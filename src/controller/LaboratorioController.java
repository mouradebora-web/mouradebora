package controller;

import dao.EquipamentoDao;
import dao.LaboratorioDao;
import model.Laboratorio;

import java.util.List;

public class LaboratorioController {

    private LaboratorioDao laboratorioDao = new LaboratorioDao();
    private EquipamentoDao equipamentoDao = new EquipamentoDao();

    public String cadastrarLaboratorio(String nome, String bloco, int capacidade) {

        if (nome == null || nome.trim().isEmpty()) {
            return "O nome do laboratorio e obrigatorio.";
        }

        if (bloco == null || bloco.trim().isEmpty()) {
            return "O bloco do laboratorio e obrigatorio.";
        }

        Laboratorio laboratorio = new Laboratorio();
        laboratorio.setNome(nome);
        laboratorio.setBloco(bloco);
        laboratorio.setCapacidade(capacidade);

        boolean sucesso = laboratorioDao.inserir(laboratorio);

        if (!sucesso) {
            return "Erro ao cadastrar laboratório. Verifique a conexao com o banco de dados.";
        }

        return "Laboratório cadastrado com sucesso!";
    }

    public String excluirLaboratorio(int id) {

        if (equipamentoDao.existeEquipamentoNoLaboratorio(id)) {
            return "Não é possível excluir o laboratório. Existem equipamentos vinculados a ele.";
        }

        boolean sucesso = laboratorioDao.excluir(id);

        if (!sucesso) {
            return "Erro ao excluir laboratório. Verifique se o ID informado existe.";
        }

        return "Laboratório excluido com sucesso!";
    }

    public List<Laboratorio> listarLaboratorios() {
        return laboratorioDao.listarTodos();
    }
}