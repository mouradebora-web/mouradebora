package view;

import controller.EquipamentoController;
import model.Equipamento;
import model.Laboratorio;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class JanelaEquipamento extends JFrame {

    private EquipamentoController controller;

    private JLabel labelTituloPrincipal;
    private JLabel labelSubtitulo;

    private JLabel labelId;
    private JTextField textoId;
    private JLabel labelPatrimonio;
    private JLabel labelDescricao;
    private JLabel labelFabricante;
    private JLabel labelLaboratorio;

    private JTextField textoPatrimonio;
    private JTextField textoDescricao;
    private JTextField textoFabricante;

    private JComboBox<Laboratorio> comboLaboratorio;

    private JButton botaoSalvar;
    private JButton botaoExcluir;

    private JTable tabelaEquipamentos;
    private DefaultTableModel modeloTabela;
    private JLabel labelTotalEquipamentos;

    private int idSelecionado = -1;

    public JanelaEquipamento() {
        controller = new EquipamentoController();
        initComponents();
        carregarLaboratorios();
        carregarTabela();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Sistema de Laboratórios - Equipamentos");
        setSize(600, 680);
        setLayout(null);
        setLocationRelativeTo(null);

        labelTituloPrincipal = new JLabel("GERENCIAMENTO DE EQUIPAMENTOS");
        labelTituloPrincipal.setFont(new Font("Arial", Font.BOLD, 16));
        labelTituloPrincipal.setBounds(30, 15, 400, 25);
        add(labelTituloPrincipal);

        labelSubtitulo = new JLabel("Cadastro de Equipamentos");
        labelSubtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        labelSubtitulo.setForeground(Color.GRAY);
        labelSubtitulo.setBounds(30, 38, 200, 15);
        add(labelSubtitulo);

        JPanel painelDados = new JPanel();
        painelDados.setLayout(null);
        painelDados.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Dados do Equipamento",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 12)
        ));
        painelDados.setBounds(20, 70, 545, 265);

        labelId = new JLabel("ID:");
        labelId.setBounds(20, 25, 90, 25);
        painelDados.add(labelId);

        textoId = new JTextField();
        textoId.setBounds(120, 25, 150, 25);
        textoId.setEnabled(false);
        painelDados.add(textoId);


        labelPatrimonio = new JLabel("Patrimônio:");
        labelPatrimonio.setBounds(20, 60, 90, 25);
        painelDados.add(labelPatrimonio);

        textoPatrimonio = new JTextField();
        textoPatrimonio.setBounds(120, 60, 400, 25);
        painelDados.add(textoPatrimonio);

        labelDescricao = new JLabel("Descrição:");
        labelDescricao.setBounds(20, 95, 90, 25);
        painelDados.add(labelDescricao);

        textoDescricao = new JTextField();
        textoDescricao.setBounds(120, 95, 400, 25);
        painelDados.add(textoDescricao);

        labelFabricante = new JLabel("Fabricante:");
        labelFabricante.setBounds(20, 130, 90, 25);
        painelDados.add(labelFabricante);

        textoFabricante = new JTextField();
        textoFabricante.setBounds(120, 130, 400, 25);
        painelDados.add(textoFabricante);

        labelLaboratorio = new JLabel("Laboratório:");
        labelLaboratorio.setBounds(20, 165, 90, 25);
        painelDados.add(labelLaboratorio);

        comboLaboratorio = new JComboBox<Laboratorio>();
        comboLaboratorio.setBounds(120, 165, 400, 25);
        painelDados.add(comboLaboratorio);

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(120, 210, 110, 30);
        painelDados.add(botaoSalvar);
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                salvarEquipamento();
            }
        });

        botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(240, 210, 110, 30);
        painelDados.add(botaoExcluir);
        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                excluirEquipamento();
            }
        });

        add(painelDados);


        JPanel painelTabela = new JPanel();
        painelTabela.setLayout(null);
        painelTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Equipamentos Cadastrados",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 12)
        ));
        painelTabela.setBounds(20, 350, 545, 240);

        modeloTabela = new DefaultTableModel(
                new Object[]{"ID", "Patrimônio", "Descrição", "Fabricante", "Laboratório"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaEquipamentos = new JTable(modeloTabela);
        tabelaEquipamentos.getColumnModel().getColumn(0).setPreferredWidth(35);
        tabelaEquipamentos.getColumnModel().getColumn(1).setPreferredWidth(90);
        tabelaEquipamentos.getColumnModel().getColumn(2).setPreferredWidth(160);
        tabelaEquipamentos.getColumnModel().getColumn(3).setPreferredWidth(90);
        tabelaEquipamentos.getColumnModel().getColumn(4).setPreferredWidth(170);

        tabelaEquipamentos.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    selecionarLinha();
                }
            }
        });

        JScrollPane scrollTabela = new JScrollPane(tabelaEquipamentos);
        scrollTabela.setBounds(15, 25, 515, 200);
        painelTabela.add(scrollTabela);

        add(painelTabela);


        labelTotalEquipamentos = new JLabel("Total de equipamentos: 0");
        labelTotalEquipamentos.setFont(new Font("Arial", Font.BOLD, 12));
        labelTotalEquipamentos.setBounds(25, 600, 200, 20);
        add(labelTotalEquipamentos);
    }

    private void carregarLaboratorios() {
        Laboratorio selecionadoAntes = (Laboratorio) comboLaboratorio.getSelectedItem();
        comboLaboratorio.removeAllItems();

        List<Laboratorio> laboratorios = controller.listarLaboratorios();

        if (laboratorios.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nenhum laboratório encontrado. Cadastre um laboratório antes de cadastrar equipamentos.");
        }

        for (Laboratorio laboratorio : laboratorios) {
            comboLaboratorio.addItem(laboratorio);
        }

        if (selecionadoAntes != null) {
            comboLaboratorio.setSelectedItem(selecionadoAntes);
        }
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Equipamento> equipamentos = controller.listarEquipamentos();

        for (Equipamento equipamento : equipamentos) {
            String labExibicao = "";
            if (equipamento.getLaboratorio() != null) {
                labExibicao = equipamento.getLaboratorio().getNome() + " (" + equipamento.getLaboratorio().getBloco() + ")";
            }

            modeloTabela.addRow(new Object[]{
                    equipamento.getId(),
                    equipamento.getPatrimonio(),
                    equipamento.getDescricao(),
                    equipamento.getFabricante(),
                    labExibicao
            });
        }

        labelTotalEquipamentos.setText("Total de equipamentos: " + equipamentos.size());
        idSelecionado = -1;
        textoId.setText("");
    }

    private void selecionarLinha() {
        int linha = tabelaEquipamentos.getSelectedRow();
        if (linha >= 0) {
            idSelecionado = (int) modeloTabela.getValueAt(linha, 0);

            List<Equipamento> lista = controller.listarEquipamentos();
            if (linha < lista.size()) {
                Equipamento eq = lista.get(linha);

                textoId.setText(String.valueOf(eq.getId()));
                textoPatrimonio.setText(eq.getPatrimonio());
                textoDescricao.setText(eq.getDescricao());
                textoFabricante.setText(eq.getFabricante());

                if (eq.getLaboratorio() != null) {
                    for (int i = 0; i < comboLaboratorio.getItemCount(); i++) {
                        Laboratorio lab = comboLaboratorio.getItemAt(i);
                        if (lab.getId() == eq.getLaboratorio().getId()) {
                            comboLaboratorio.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        } else {
            idSelecionado = -1;
            limparCampos();
        }
    }

    private void salvarEquipamento() {
        String patrimonio = textoPatrimonio.getText();
        String descricao = textoDescricao.getText();
        String fabricante = textoFabricante.getText();
        Laboratorio laboratorio = (Laboratorio) comboLaboratorio.getSelectedItem();

        String mensagem = controller.cadastrarEquipamento(patrimonio, descricao, fabricante, laboratorio);
        JOptionPane.showMessageDialog(this, mensagem);

        limparCampos();
        carregarTabela();
    }

    private void excluirEquipamento() {
        if (idSelecionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um equipamento na tabela para excluir.");
            return;
        }

        String mensagem = controller.excluirEquipamento(idSelecionado);
        JOptionPane.showMessageDialog(this, mensagem);

        limparCampos();
        carregarTabela();
    }

    private void limparCampos() {
        textoId.setText("");
        textoPatrimonio.setText("");
        textoDescricao.setText("");
        textoFabricante.setText("");
        if (comboLaboratorio.getItemCount() > 0) {
            comboLaboratorio.setSelectedIndex(0);
        }
        tabelaEquipamentos.clearSelection();
    }
}