import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPessoaApp extends JFrame {

    private Pessoa umaPessoa;
    private JTextField numeroField;
    private JTextField nomeField;
    private JTextField idadeField;
    private JRadioButton masculinoRadio;
    private JRadioButton femininoRadio;
    private ButtonGroup sexoGroup;

    public FormPessoaApp() {
        setTitle("FormPessoa - Versão 03 (JRadioButton)");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Painel de Formulário
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. Número (kp) - Não acessível à digitação
        formPanel.add(new JLabel("Número (kp):"));
        numeroField = new JTextField("0");
        numeroField.setEditable(false);
        formPanel.add(numeroField);

        // 2. Nome
        formPanel.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        formPanel.add(nomeField);

        // 3. Idade
        formPanel.add(new JLabel("Idade:"));
        idadeField = new JTextField();
        formPanel.add(idadeField);

        // 4. Sexo (JRadioButton)
        formPanel.add(new JLabel("Sexo:"));
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        masculinoRadio = new JRadioButton("M");
        femininoRadio = new JRadioButton("F");
        sexoGroup = new ButtonGroup();
        sexoGroup.add(masculinoRadio);
        sexoGroup.add(femininoRadio);
        radioPanel.add(masculinoRadio);
        radioPanel.add(femininoRadio);
        formPanel.add(radioPanel);

        add(formPanel, BorderLayout.CENTER);

        // Painel de Botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton okButton = new JButton("OK");
        JButton mostrarButton = new JButton("Mostrar");
        JButton sairButton = new JButton("Sair");

        buttonPanel.add(okButton);
        buttonPanel.add(mostrarButton);
        buttonPanel.add(sairButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Ações dos Botões
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    cadastrarPessoa();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(FormPessoaApp.this, ex.getMessage(), "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        mostrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPessoa();
            }
        });

        sairButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void cadastrarPessoa() throws Exception {
        // 1. Validação de Campos Obrigatórios
        String nome = nomeField.getText().trim();
        String idadeStr = idadeField.getText().trim();
        char sexo;

        if (nome.isEmpty() || idadeStr.isEmpty() || sexoGroup.getSelection() == null) {
            throw new Exception("Todos os campos (Nome, Idade e Sexo) são de preenchimento obrigatório.");
        }

        // 2. Validação e Conversão de Idade
        int idade;
        try {
            idade = Integer.parseInt(idadeStr);
            if (idade < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            throw new Exception("Idade inválida. Por favor, insira um número inteiro positivo.");
        }

        // 3. Validação de Sexo (já garantida pelo JRadioButton e validação de seleção)
        if (masculinoRadio.isSelected()) {
            sexo = 'M';
        } else if (femininoRadio.isSelected()) {
            sexo = 'F';
        } else {
            // Não deve acontecer se a validação de seleção funcionar, mas por segurança
            throw new Exception("Selecione o sexo (M ou F).");
        }

        // 4. Transferir dados para o objeto "UmaPessoa"
        umaPessoa = new Pessoa(nome, sexo, idade);
        Pessoa.setKp(); // Incrementa o contador estático
        numeroField.setText(String.valueOf(Pessoa.getKp())); // Atualiza o campo kp

        JOptionPane.showMessageDialog(this, "Pessoa cadastrada com sucesso!\nKP atual: " + Pessoa.getKp(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        
        // Limpar campos após o cadastro (opcional, mas boa prática)
        nomeField.setText("");
        idadeField.setText("");
        sexoGroup.clearSelection();
    }

    private void mostrarPessoa() {
        if (umaPessoa == null) {
            JOptionPane.showMessageDialog(this, "Nenhuma pessoa cadastrada ainda.", "Dados da Pessoa", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String dados = String.format(
            "--- Dados da Última Pessoa Cadastrada ---\n" +
            "KP (Total de Pessoas): %d\n" +
            "Nome: %s\n" +
            "Sexo: %c\n" +
            "Idade: %d",
            Pessoa.getKp(),
            umaPessoa.getNome(),
            umaPessoa.getSexo(),
            umaPessoa.getIdade()
        );

        JOptionPane.showMessageDialog(this, dados, "Dados da Pessoa", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPessoaApp().setVisible(true);
            }
        });
    }
}

//Cauê Farias Martins CB3022595
//CBTLPR2 - Trabalho Prático 03
