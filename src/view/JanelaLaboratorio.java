package view;

import controller.LaboratorioController;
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

public class JanelaLaboratorio extends JFrame {

    private LaboratorioController controller;

    private JLabel labelTituloPrincipal;
    private JLabel labelSubtitulo;

    private JLabel labelId;
    private JTextField textoId;
    private JLabel labelNome;
    private JTextField textoNome;
    private JLabel labelBloco;
    private JTextField textoBloco;
    private JLabel labelCapacidade;
    private JTextField textoCapacidade;

    private JButton botaoSalvar;
    private JButton botaoExcluir;

    private JTable tabelaLaboratorios;
    private DefaultTableModel modeloTabela;
    private JLabel labelTotalLaboratorios;

    private int idSelecionado = -1;

    public JanelaLaboratorio() {
        controller = new LaboratorioController();
        initComponents();
        carregarTabela();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle("Sistema de Laboratórios - Laboratórios");
        setSize(600, 650);
        setLayout(null);
        setLocationRelativeTo(null);

        labelTituloPrincipal = new JLabel("GERENCIAMENTO DE LABORATÓRIOS");
        labelTituloPrincipal.setFont(new Font("Arial", Font.BOLD, 16));
        labelTituloPrincipal.setBounds(30, 15, 400, 25);
        add(labelTituloPrincipal);

        labelSubtitulo = new JLabel("Cadastro de Laboratórios");
        labelSubtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        labelSubtitulo.setForeground(Color.GRAY);
        labelSubtitulo.setBounds(30, 38, 200, 15);
        add(labelSubtitulo);


        JPanel painelDados = new JPanel();
        painelDados.setLayout(null);
        painelDados.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Dados do Laboratório",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 12)
        ));
        painelDados.setBounds(20, 70, 545, 230);

        labelId = new JLabel("ID:");
        labelId.setBounds(20, 30, 90, 25);
        painelDados.add(labelId);

        textoId = new JTextField();
        textoId.setBounds(120, 30, 150, 25);
        textoId.setEnabled(false);
        painelDados.add(textoId);

        labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 65, 90, 25);
        painelDados.add(labelNome);

        textoNome = new JTextField();
        textoNome.setBounds(120, 65, 400, 25);
        painelDados.add(textoNome);

        labelBloco = new JLabel("Bloco:");
        labelBloco.setBounds(20, 100, 90, 25);
        painelDados.add(labelBloco);

        textoBloco = new JTextField();
        textoBloco.setBounds(120, 100, 400, 25);
        painelDados.add(textoBloco);

        labelCapacidade = new JLabel("Capacidade:");
        labelCapacidade.setBounds(20, 135, 90, 25);
        painelDados.add(labelCapacidade);

        textoCapacidade = new JTextField();
        textoCapacidade.setBounds(120, 135, 400, 25);
        painelDados.add(textoCapacidade);

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(120, 180, 110, 30);
        painelDados.add(botaoSalvar);
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                salvarLaboratorio();
            }
        });

        botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(240, 180, 110, 30);
        painelDados.add(botaoExcluir);
        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                excluirLaboratorio();
            }
        });

        add(painelDados);

        JPanel painelTabela = new JPanel();
        painelTabela.setLayout(null);
        painelTabela.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Laboratórios Cadastrados",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 12)
        ));
        painelTabela.setBounds(20, 315, 545, 240);

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "Bloco", "Capacidade"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaLaboratorios = new JTable(modeloTabela);
        tabelaLaboratorios.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabelaLaboratorios.getColumnModel().getColumn(1).setPreferredWidth(240);
        tabelaLaboratorios.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabelaLaboratorios.getColumnModel().getColumn(3).setPreferredWidth(80);

        tabelaLaboratorios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    selecionarLinha();
                }
            }
        });

        JScrollPane scrollTabela = new JScrollPane(tabelaLaboratorios);
        scrollTabela.setBounds(15, 25, 515, 200);
        painelTabela.add(scrollTabela);

        add(painelTabela);


        labelTotalLaboratorios = new JLabel("Total de laboratórios: 0");
        labelTotalLaboratorios.setFont(new Font("Arial", Font.BOLD, 12));
        labelTotalLaboratorios.setBounds(25, 565, 200, 20);
        add(labelTotalLaboratorios);
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);

        List<Laboratorio> laboratorios = controller.listarLaboratorios();

        for (Laboratorio laboratorio : laboratorios) {
            modeloTabela.addRow(new Object[]{
                    laboratorio.getId(),
                    laboratorio.getNome(),
                    laboratorio.getBloco(),
                    laboratorio.getCapacidade()
            });
        }

        labelTotalLaboratorios.setText("Total de laboratórios: " + laboratorios.size());

        idSelecionado = -1;
        textoId.setText("");
    }

    private void selecionarLinha() {
        int linha = tabelaLaboratorios.getSelectedRow();
        if (linha >= 0) {
            idSelecionado = (int) modeloTabela.getValueAt(linha, 0);

            // Povoa os campos de texto com os dados da linha selecionada
            textoId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
            textoNome.setText((String) modeloTabela.getValueAt(linha, 1));
            textoBloco.setText((String) modeloTabela.getValueAt(linha, 2));
            textoCapacidade.setText(String.valueOf(modeloTabela.getValueAt(linha, 3)));
        } else {
            idSelecionado = -1;
            limparCampos();
        }
    }

    private void salvarLaboratorio() {
        String nome = textoNome.getText();
        String bloco = textoBloco.getText();
        String capacidadeTexto = textoCapacidade.getText();

        int capacidade;
        try {
            capacidade = Integer.parseInt(capacidadeTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "A capacidade deve ser um número inteiro.");
            return;
        }

        String mensagem = controller.cadastrarLaboratorio(nome, bloco, capacidade);
        JOptionPane.showMessageDialog(this, mensagem);

        limparCampos();
        carregarTabela();
    }

    private void excluirLaboratorio() {
        if (idSelecionado == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um laboratório na tabela para excluir.");
            return;
        }

        String mensagem = controller.excluirLaboratorio(idSelecionado);
        JOptionPane.showMessageDialog(this, mensagem);

        limparCampos();
        carregarTabela();
    }

    private void limparCampos() {
        textoId.setText("");
        textoNome.setText("");
        textoBloco.setText("");
        textoCapacidade.setText("");
        tabelaLaboratorios.clearSelection();
    }
}