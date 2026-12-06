/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkgfinal;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author cavia
 */
public class TelaAluno extends JFrame {

    private JPanel painelPrincipal = new JPanel();
    private JPanel painelBotoes = new JPanel();

    private JPanel linhaNome = new JPanel();
    private JPanel linhaIdade = new JPanel();
    private JPanel linhaPeso = new JPanel();
    private JPanel linhaAltura = new JPanel();
    private JPanel linhaObjetivo = new JPanel();

    // Labels
    private JLabel lblnome = new JLabel("Nome:");
    private JLabel lblidade = new JLabel("Idade:");
    private JLabel lblpeso = new JLabel("Peso (kg):");
    private JLabel lblaltura = new JLabel("Altura (m):");
    private JLabel lblobjetivo = new JLabel("Objetivo:");

    // Campos de texto
    private JTextField txtnome = new JTextField(20);
    private JTextField txtidade = new JTextField(5);
    private JTextField txtpeso = new JTextField(8);
    private JTextField txtaltura = new JTextField(8);
    private JTextField txtobjetivo = new JTextField(20);

    // Botões
    private JButton btnIncluir = new JButton("Incluir");
    private JButton btnLimpar = new JButton("Limpar");
    private JButton btnApresentaDados = new JButton("Apresenta Dados");
    private JButton btnSair = new JButton("Sair");

    public TelaAluno() {
        super("Tela de Cadastro");

        // Layout dos painéis
        painelPrincipal.setLayout(new GridLayout(5, 1, 5, 5));
        painelBotoes.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Organizando os campos
        linhaNome.setLayout(new FlowLayout(FlowLayout.LEFT));
        linhaNome.add(lblnome);
        linhaNome.add(txtnome);

        linhaIdade.setLayout(new FlowLayout(FlowLayout.LEFT));
        linhaIdade.add(lblidade);
        linhaIdade.add(txtidade);

        linhaPeso.setLayout(new FlowLayout(FlowLayout.LEFT));
        linhaPeso.add(lblpeso);
        linhaPeso.add(txtpeso);

        linhaAltura.setLayout(new FlowLayout(FlowLayout.LEFT));
        linhaAltura.add(lblaltura);
        linhaAltura.add(txtaltura);

        linhaObjetivo.setLayout(new FlowLayout(FlowLayout.LEFT));
        linhaObjetivo.add(lblobjetivo);
        linhaObjetivo.add(txtobjetivo);

        // Adicionando as linhas ao painel principal
        painelPrincipal.add(linhaNome);
        painelPrincipal.add(linhaIdade);
        painelPrincipal.add(linhaPeso);
        painelPrincipal.add(linhaAltura);
        painelPrincipal.add(linhaObjetivo);

        // Botões
        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        // Adicionando os painéis à janela
        add(painelPrincipal, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        btnLimpar.addActionListener(e -> {
            txtnome.setText("");
            txtidade.setText("");
            txtpeso.setText("");
            txtaltura.setText("");
            txtobjetivo.setText("");
        });

        btnIncluir.addActionListener(e -> {
            String nome = txtnome.getText().trim();
            String objetivo = txtobjetivo.getText().trim();
            try {
                int idade = Integer.parseInt(txtidade.getText().trim());
                float peso = Float.parseFloat(txtpeso.getText().trim());
                float altura = Float.parseFloat(txtaltura.getText().trim());

                Aluno aluno = new Aluno(nome, idade, peso, altura, objetivo);

                JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");
                
                Conexao.inserirAluno(aluno);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite apenas números.");
                return;
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
                return;
            }

        });
        
        btnApresentaDados.addActionListener(e -> {
            String nome = txtnome.getText().trim();
            String objetivo = txtobjetivo.getText().trim();
            try {
                int idade = Integer.parseInt(txtidade.getText().trim());
                float peso = Float.parseFloat(txtpeso.getText().trim());
                float altura = Float.parseFloat(txtaltura.getText().trim());

                Aluno aluno = new Aluno(nome, idade, peso, altura, objetivo);
                String json = aluno.toJson();

                JOptionPane.showMessageDialog(
                        this,
                        json,
                        "Dados em JSON",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Digite apenas números.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        
        btnSair.addActionListener(e -> {
            dispose();
        });
    }
}
