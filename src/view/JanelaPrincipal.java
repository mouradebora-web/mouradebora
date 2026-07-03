package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPrincipal extends JFrame {

    private JButton botaoLaboratorio;
    private JButton botaoEquipamento;

    public JanelaPrincipal() {
        initComponents();
    }

    private void initComponents() {

        botaoLaboratorio = new JButton();
        botaoEquipamento = new JButton();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Sistema de Laboratorios");
        setLayout(null);

        botaoLaboratorio.setText("Gerenciar Laboratorios");
        botaoLaboratorio.setBounds(40, 40, 220, 40);
        add(botaoLaboratorio);

        botaoLaboratorio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                JanelaLaboratorio janela = new JanelaLaboratorio();
                janela.setVisible(true);
            }
        });

        botaoEquipamento.setText("Gerenciar Equipamentos");
        botaoEquipamento.setBounds(40, 100, 220, 40);
        add(botaoEquipamento);

        botaoEquipamento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                JanelaEquipamento janela = new JanelaEquipamento();
                janela.setVisible(true);
            }
        });

        setSize(320, 220);
        setLocationRelativeTo(null);
    }
}
