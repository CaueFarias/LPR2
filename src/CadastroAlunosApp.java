import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class CadastroAlunosApp extends JFrame {
    private List<Aluno> listaAlunos;
    private JTextField nomeAlunoField;
    private JLabel statusLabel;

    public CadastroAlunosApp() {
        listaAlunos = new ArrayList<>();
        setTitle("Cadastro de Alunos");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 1));

        // Painel para entrada de nome
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Nome do Aluno:"));
        nomeAlunoField = new JTextField(20);
        inputPanel.add(nomeAlunoField);
        mainPanel.add(inputPanel);

        // Painel para botões
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton okButton = new JButton("Ok");
        JButton clearButton = new JButton("Limpar");
        JButton showButton = new JButton("Mostrar");
        JButton exitButton = new JButton("Sair");

        buttonPanel.add(okButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(showButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel);

        // Label de status
        statusLabel = new JLabel("Pronto para cadastrar!", SwingConstants.CENTER);
        mainPanel.add(statusLabel);

        add(mainPanel);

        // Ações dos botões
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cadastrarAluno();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparCampos();
            }
        });

        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarAlunos();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void cadastrarAluno() {
        String nome = nomeAlunoField.getText().trim();
        if (!nome.isEmpty()) {
            Aluno aluno = new Aluno(nome);
            listaAlunos.add(aluno);
            statusLabel.setText("Aluno '" + nome + "' cadastrado com sucesso!");
            nomeAlunoField.setText(""); // Limpa o campo após cadastrar
        } else {
            statusLabel.setText("Por favor, digite o nome do aluno.");
        }
    }

    private void limparCampos() {
        nomeAlunoField.setText("");
        statusLabel.setText("Campos limpos.");
    }

    private void mostrarAlunos() {
        if (listaAlunos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum aluno cadastrado ainda.", "Alunos Cadastrados", JOptionPane.INFORMATION_MESSAGE);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Alunos Cadastrados:\n");
            for (Aluno aluno : listaAlunos) {
                sb.append(aluno.toString()).append("\n");
            }
            JOptionPane.showMessageDialog(this, sb.toString(), "Alunos Cadastrados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CadastroAlunosApp().setVisible(true);
            }
        });
    }
}
