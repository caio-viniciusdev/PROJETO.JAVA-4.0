import javax.swing.*;

public class MinhaJanelaAluno {

    public static void main(String[] args) {

        JFrame janela = new JFrame("Cadastro Aluno");

        janela.setSize(300, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Usando posicionamento absoluto
        janela.setLayout(null);

        // MATRÍCULA
        JLabel lblMatricula = new JLabel("Matrícula:");
        lblMatricula.setBounds(10, 10, 80, 25);

        JtextField txtMatricula = new JTextField();
        txtMatricula.setBounds(100, 10, 160, 25);

        // NOME
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(10, 10, 80, 25);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(100, 10, 160, 25);

        // IDADE
        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(10, 40, 80, 25);

        JTextField txtIdade = new JTextField();
        txtIdade.setBounds(100, 40, 160, 25);

        // CPF
        JLabel lblCpf = new JLabel("CPF:");
        lblCpf.setBounds(10, 70, 80, 25);

        JTextField txtCpf = new JTextField();
        txtCpf.setBounds(100, 70, 160, 25);

        // BOTÃO
        JButton btnCadastrar = new JButton("CADASTRAR");
        btnCadastrar.setBounds(10, 110, 250, 30);

        // Adiciona os componentes na janela
        janela.add(lblNome);
        janela.add(txtNome);

        janela.add(lblIdade);
        janela.add(txtIdade);

        janela.add(lblCpf);
        janela.add(txtCpf);

        janela.add(btnCadastrar);

        // Evento do botão
        btnCadastrar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                int idade = Integer.parseInt(txtIdade.getText());
                String cpf = txtCpf.getText();

                JOptionPane.showConfirmDialog(
                        janela,
                        "Nome: " + nome +
                        "\nIdade: " + idade +
                        "\nCPF: " + cpf,
                        "Confirmação de Cadastro",
                        JOptionPane.OK_CANCEL_OPTION
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        janela,
                        "Digite uma idade válida!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        janela.setLocationRelativeTo(null); // Centraliza a janela
        janela.setVisible(true);
    }
}