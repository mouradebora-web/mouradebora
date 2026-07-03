package controller;

import dao.EquipamentoDao;
import dao.LaboratorioDao;
import model.Equipamento;
import model.Laboratorio;

import java.util.List;

public class EquipamentoController {

    private EquipamentoDao equipamentoDao = new EquipamentoDao();
    private LaboratorioDao laboratorioDao = new LaboratorioDao();

    public String cadastrarEquipamento(String patrimonio, String descricao, String fabricante, Laboratorio laboratorio) {

        if (patrimonio == null || patrimonio.trim().isEmpty()) {
            return "O patrimonio do equipamento e obrigatorio.";
        }

        if (laboratorio == null) {
            return "Selecione um laboratório para o equipamento.";
        }

        if (equipamentoDao.existePatrimonio(patrimonio)) {
            return "Já existe um equipamento cadastrado com este mesmo número.";
        }

        Equipamento equipamento = new Equipamento();
        equipamento.setPatrimonio(patrimonio);
        equipamento.setDescricao(descricao);
        equipamento.setFabricante(fabricante);
        equipamento.setLaboratorio(laboratorio);

        boolean sucesso = equipamentoDao.inserir(equipamento);

        if (!sucesso) {
            return "Erro ao cadastrar equipamento. Verifique a conexao com o banco de dados.";
        }

        return "Equipamento cadastrado com sucesso!";
    }

    public String excluirEquipamento(int id) {

        boolean sucesso = equipamentoDao.excluir(id);

        if (!sucesso) {
            return "Erro ao excluir equipamento. Verifique se o ID informado existe.";
        }

        return "Equipamento excluido com sucesso!";
    }

    public List<Laboratorio> listarLaboratorios() {
        return laboratorioDao.listarTodos();
    }

    public List<Equipamento> listarEquipamentos() {
        return equipamentoDao.listarTodos();
    }
}