import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
//João Victor dos Santos, Luis Tiago Ferreira

public class Main extends JFrame {

    private final JTextField campoNome = new JTextField(20);
    private final JTextField campoIdade = new JTextField(20);
    private final JTextField campoPeso = new JTextField(20);
    private final JTextField campoAltura = new JTextField(20);
    private final JTextField campoObjetivo = new JTextField(20);

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=AcademiaDB;encrypt=true;trustServerCertificate=true";
    private static final String USUARIO = "sa";
    private static final String SENHA = "12345";

    public Main() {
        setTitle("Cadastro de Aluno - Academia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        adicionarCampo(painel, gbc, 0, "Nome:", campoNome);
        adicionarCampo(painel, gbc, 1, "Idade:", campoIdade);
        adicionarCampo(painel, gbc, 2, "Peso:", campoPeso);
        adicionarCampo(painel, gbc, 3, "Altura:", campoAltura);
        adicionarCampo(painel, gbc, 4, "Objetivo:", campoObjetivo);

        JButton botaoIncluir = new JButton("Incluir");
        JButton botaoLimpar = new JButton("Limpar");
        JButton botaoApresentar = new JButton("Apresenta Dados");
        JButton botaoSair = new JButton("Sair");

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        painelBotoes.add(botaoIncluir);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoApresentar);
        painelBotoes.add(botaoSair);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        painel.add(painelBotoes, gbc);

        add(painel);

        botaoIncluir.addActionListener(e -> incluirAluno());
        botaoLimpar.addActionListener(e -> limparCampos());
        botaoApresentar.addActionListener(e -> apresentarDados());
        botaoSair.addActionListener(e -> System.exit(0));
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints gbc,
                                int linha, String texto, JTextField campo) {
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.weightx = 0;
        painel.add(new JLabel(texto), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        painel.add(campo, gbc);
    }

    private void incluirAluno() {
        String sql = "INSERT INTO Aluno (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, campoNome.getText());
            comando.setInt(2, Integer.parseInt(campoIdade.getText()));
            comando.setFloat(3, Float.parseFloat(campoPeso.getText().replace(",", ".")));
            comando.setFloat(4, Float.parseFloat(campoAltura.getText().replace(",", ".")));
            comando.setString(5, campoObjetivo.getText());

            comando.executeUpdate();

            JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");

        } catch (SQLException | NumberFormatException erro) {
            JOptionPane.showMessageDialog(this,
                    "Não foi possível cadastrar o aluno.\n" + erro.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        campoPeso.setText("");
        campoAltura.setText("");
        campoObjetivo.setText("");
        campoNome.requestFocus();
    }

    private void apresentarDados() {
        String json = "{\n"
                + "  \"nome\": \"" + escaparJson(campoNome.getText()) + "\",\n"
                + "  \"idade\": " + campoIdade.getText() + ",\n"
                + "  \"peso\": " + numeroJson(campoPeso.getText()) + ",\n"
                + "  \"altura\": " + numeroJson(campoAltura.getText()) + ",\n"
                + "  \"objetivo\": \"" + escaparJson(campoObjetivo.getText()) + "\"\n"
                + "}";

        JOptionPane.showMessageDialog(this, json, "Dados do Aluno (JSON)",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private String escaparJson(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private String numeroJson(String texto) {
        return texto.replace(",", ".");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
