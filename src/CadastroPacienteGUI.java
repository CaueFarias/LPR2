//Caue Farias CB3022595

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class CadastroPacienteGUI extends JFrame {

    private JTextField nomeField, idadeField, pesoField, alturaField;
    private PacienteDAO pacienteDAO;

    public CadastroPacienteGUI() {
        super("Cadastro de Pacientes");
        pacienteDAO = new PacienteDAO();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Painel de Dados
        JPanel dataPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        dataPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        nomeField = new JTextField();
        idadeField = new JTextField();
        pesoField = new JTextField();
        alturaField = new JTextField();

        dataPanel.add(new JLabel("ID (Automático):"));
        dataPanel.add(new JLabel("Será gerado pelo BD")); // Placeholder para ID
        dataPanel.add(new JLabel("Nome (String):"));
        dataPanel.add(nomeField);
        dataPanel.add(new JLabel("Idade (int):"));
        dataPanel.add(idadeField);
        dataPanel.add(new JLabel("Peso (float):"));
        dataPanel.add(pesoField);
        dataPanel.add(new JLabel("Altura (float):"));
        dataPanel.add(alturaField);

        add(dataPanel, BorderLayout.CENTER);

        // Painel de Botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton incluirButton = new JButton("Incluir");
        JButton limparButton = new JButton("Limpar");
        JButton apresentarDadosButton = new JButton("Apresentar Dados");
        JButton pesquisarButton = new JButton("Pesquisar");
        JButton creditosButton = new JButton("Créditos");
        JButton sairButton = new JButton("Sair");

        buttonPanel.add(incluirButton);
        buttonPanel.add(limparButton);
        buttonPanel.add(apresentarDadosButton);
        buttonPanel.add(pesquisarButton);
        buttonPanel.add(creditosButton);
        buttonPanel.add(sairButton);

        add(buttonPanel, BorderLayout.SOUTH);

        
        incluirButton.addActionListener(e -> incluirPaciente());
        limparButton.addActionListener(e -> limparCampos());
        apresentarDadosButton.addActionListener(e -> apresentarDados());
        pesquisarButton.addActionListener(e -> pesquisarPaciente());
        creditosButton.addActionListener(e -> apresentarCreditos());
        sairButton.addActionListener(e -> System.exit(0));
    }

    private void limparCampos() {
        nomeField.setText("");
        idadeField.setText("");
        pesoField.setText("");
        alturaField.setText("");
    }

    private void incluirPaciente() {
        try {
            String nome = nomeField.getText().trim();
            int idade = Integer.parseInt(idadeField.getText().trim());
            float peso = Float.parseFloat(pesoField.getText().trim());
            float altura = Float.parseFloat(alturaField.getText().trim());

            
            if (nome.isEmpty() || idade <= 0 || peso <= 0 || altura <= 0) {
                JOptionPane.showMessageDialog(this, "Todos os campos são obrigatórios e devem ser válidos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Paciente novoPaciente = new Paciente(nome, idade, peso, altura);
            pacienteDAO.incluir(novoPaciente);
            
            JOptionPane.showMessageDialog(this, "Paciente incluído com sucesso!\nID gerado: " + novoPaciente.getId(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro de tipo de dados. Idade deve ser inteiro, Peso e Altura devem ser números decimais.", "Erro de Tipo", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao incluir no banco de dados: " + ex.getMessage(), "Erro de BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void apresentarDados() {
        String nomePesquisa = JOptionPane.showInputDialog(this, "Digite o nome (ou parte) para apresentar todos os dados:");
        if (nomePesquisa != null && !nomePesquisa.trim().isEmpty()) {
            try {
                List<Paciente> pacientes = pacienteDAO.pesquisarPorNome(nomePesquisa);
                if (pacientes.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nenhum paciente encontrado com o nome: " + nomePesquisa, "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                StringBuilder sb = new StringBuilder("Pacientes Encontrados:\n\n");
                for (Paciente p : pacientes) {
                    sb.append(p.toString()).append("\n---\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString(), "Dados dos Pacientes", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao pesquisar no banco de dados: " + ex.getMessage(), "Erro de BD", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void pesquisarPaciente() {
        String nomePesquisa = JOptionPane.showInputDialog(this, "Digite o nome (ou parte) para pesquisar:");
        if (nomePesquisa != null && !nomePesquisa.trim().isEmpty()) {
            try {
                List<Paciente> pacientes = pacienteDAO.pesquisarPorNome(nomePesquisa);
                if (pacientes.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nenhum paciente encontrado com o nome: " + nomePesquisa, "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, pacientes.size() + " paciente(s) encontrado(s) com o nome: " + nomePesquisa, "Resultado da Pesquisa", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao pesquisar no banco de dados: " + ex.getMessage(), "Erro de BD", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void apresentarCreditos() {
        JOptionPane.showMessageDialog(this, "Trabalho Prático - CBTLPR2\nDesenvolvido por: [Nome da Dupla]", "Créditos", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CadastroPacienteGUI().setVisible(true));
    }
}

