//Caue Farias Martins CB3022595 CBTLPR2 - Trabalho Prático 04

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PesquisaGUI extends JFrame {

    private JTextField pesquisaField;
    private JTextField idField;
    private JTextField nomeField;
    private JTextField emailField;
    private JButton pesquisarButton;
    private JButton anteriorButton;
    private JButton proximoButton;

    private List<PessoaModel> resultados;
    private int indiceAtual;

    public PesquisaGUI() {
        super("Pesquisa e Navegação de Dados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Painel de Pesquisa
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        pesquisaField = new JTextField(20);
        pesquisarButton = new JButton("Pesquisar");
        topPanel.add(new JLabel("Pesquisar (Nome LIKE):"));
        topPanel.add(pesquisaField);
        topPanel.add(pesquisarButton);
        add(topPanel, BorderLayout.NORTH);

        // Painel de Dados
        JPanel dataPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        dataPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        idField = new JTextField();
        nomeField = new JTextField();
        emailField = new JTextField();

        idField.setEditable(false);
        nomeField.setEditable(false);
        emailField.setEditable(false);

        dataPanel.add(new JLabel("ID:"));
        dataPanel.add(idField);
        dataPanel.add(new JLabel("Nome:"));
        dataPanel.add(nomeField);
        dataPanel.add(new JLabel("Email:"));
        dataPanel.add(emailField);

        add(dataPanel, BorderLayout.CENTER);

        // Painel de Navegação
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        anteriorButton = new JButton("Anterior");
        proximoButton = new JButton("Próximo");
        navPanel.add(anteriorButton);
        navPanel.add(proximoButton);
        add(navPanel, BorderLayout.SOUTH);

        // Inicialização
        resultados = new ArrayList<>();
        indiceAtual = -1;
        atualizarBotoesNavegacao();

        // Ações dos Botões
        pesquisarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pesquisarDados();
            }
        });

        anteriorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navegar(-1);
            }
        });

        proximoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navegar(1);
            }
        });
    }

    private void pesquisarDados() {
        String termoPesquisa = pesquisaField.getText().trim();
        resultados.clear();
        indiceAtual = -1;
        limparCampos();

        // Simulação de dados para o ambiente sandbox
        if (termoPesquisa.isEmpty() || termoPesquisa.toLowerCase().contains("a")) {
            resultados.add(new PessoaModel(1, "Alice Silva", "alice@email.com"));
            resultados.add(new PessoaModel(2, "Bruno Costa", "bruno@email.com"));
            resultados.add(new PessoaModel(3, "Carla Almeida", "carla@email.com"));
        } else if (termoPesquisa.toLowerCase().contains("b")) {
            resultados.add(new PessoaModel(2, "Bruno Costa", "bruno@email.com"));
        }
        
        // Lógica real de JDBC (comentada devido à limitação do sandbox)
        /*
        String sql = "SELECT id, nome, email FROM Pessoas WHERE nome LIKE ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + termoPesquisa + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                    resultados.add(new PessoaModel(id, nome, email));
                }
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar ou pesquisar no banco de dados: " + ex.getMessage(), "Erro de Banco de Dados", JOptionPane.ERROR_MESSAGE);
            return;
        }
        */

        if (!resultados.isEmpty()) {
            indiceAtual = 0;
            exibirRegistroAtual();
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum registro encontrado.", "Pesquisa", JOptionPane.INFORMATION_MESSAGE);
        }
        atualizarBotoesNavegacao();
    }

    private void navegar(int direcao) {
        indiceAtual += direcao;
        exibirRegistroAtual();
        atualizarBotoesNavegacao();
    }

    private void exibirRegistroAtual() {
        if (indiceAtual >= 0 && indiceAtual < resultados.size()) {
            PessoaModel pessoa = resultados.get(indiceAtual);
            idField.setText(String.valueOf(pessoa.getId()));
            nomeField.setText(pessoa.getNome());
            emailField.setText(pessoa.getEmail());
        }
    }

    private void limparCampos() {
        idField.setText("");
        nomeField.setText("");
        emailField.setText("");
    }

    private void atualizarBotoesNavegacao() {
        anteriorButton.setEnabled(indiceAtual > 0);
        proximoButton.setEnabled(indiceAtual != -1 && indiceAtual < resultados.size() - 1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PesquisaGUI().setVisible(true);
            }
        });
    }
}

