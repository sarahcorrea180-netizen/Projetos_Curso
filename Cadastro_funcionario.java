import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Cadastro_funcionario extends JFrame {
    private static final String URL = "jdbc:mysql://localhost:3306/controle_de_ferramentas";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private JComboBox<String> cbClasse;
    private int idColaborador; 
    private String nomeUsuario;
    private String setorUsuario;

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new Cadastro_funcionario().setVisible(true));
    }

    public Cadastro_funcionario() {
        setTitle("Cadastro do Funcionário");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(15, 15, 20));

        Font fonteTitulo = new Font("Arial", Font.BOLD, 26);
        Font fonteLabel = new Font("Arial", Font.PLAIN, 14);
        Font fonteCampo = new Font("Arial", Font.PLAIN, 15);

        ImageIcon logoIcon = new ImageIcon("logo.png");
        Image logoImg = logoIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(logoImg);

        JLabel lblLogo = new JLabel(logoIcon);
        lblLogo.setBounds(60, 30, 40, 40);
        add(lblLogo);

        JLabel lblTitulo = new JLabel("Cadastre-se");
        lblTitulo.setBounds(110, 30, 200, 40);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(fonteTitulo);
        add(lblTitulo);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(60, 100, 100, 20);
        lblNome.setForeground(Color.LIGHT_GRAY);
        lblNome.setFont(fonteLabel);
        add(lblNome);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(60, 125, 280, 35);
        txtNome.setFont(fonteCampo);
        estilizarCampo(txtNome);
        add(txtNome);

        JLabel lblContato = new JLabel("Contato");
        lblContato.setBounds(60, 170, 100, 20);
        lblContato.setForeground(Color.LIGHT_GRAY);
        lblContato.setFont(fonteLabel);
        add(lblContato);

        JTextField txtContato = new JTextField("+55 (47)****-**");
        txtContato.setBounds(60, 195, 280, 35);
        txtContato.setFont(fonteCampo);
        txtContato.setForeground(Color.GRAY);
        txtContato.setBackground(Color.WHITE);
        estilizarCampo(txtContato);
        add(txtContato);

        txtContato.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (txtContato.getText().equals("+55 (47)****-**")) {
                    txtContato.setText("");
                    txtContato.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (txtContato.getText().isEmpty()) {
                    txtContato.setForeground(Color.GRAY);
                    txtContato.setText("+55 (47)****-**");
                }
            }
        });

        JLabel lblSetor = new JLabel("Setor");
        lblSetor.setBounds(60, 240, 100, 20);
        lblSetor.setForeground(Color.LIGHT_GRAY);
        lblSetor.setFont(fonteLabel);
        add(lblSetor);

        String[] setor = {"S-1", "S-2", "S-3", "S-4", "S-5", "S-6"};
        cbClasse = new JComboBox<>(setor);
        cbClasse.setBounds(60, 265, 280, 35);
        cbClasse.setFont(fonteCampo);
        cbClasse.setBackground(Color.WHITE);
        cbClasse.setForeground(Color.BLACK);
        cbClasse.setBorder(BorderFactory.createLineBorder(new Color(30, 50, 90), 2, true));
        add(cbClasse);

        JLabel lblSenha = new JLabel("Senha");
        lblSenha.setBounds(60, 310, 100, 20);
        lblSenha.setForeground(Color.LIGHT_GRAY);
        lblSenha.setFont(fonteLabel);
        add(lblSenha);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(60, 335, 280, 35);
        txtSenha.setFont(fonteCampo);
        estilizarCampo(txtSenha);
        add(txtSenha);

        JButton btnCadastro = new JButton("Cadastrar");
        btnCadastro.setBounds(60, 400, 280, 40);
        btnCadastro.setBackground(new Color(200, 40, 40));
        btnCadastro.setForeground(Color.WHITE);
        btnCadastro.setFont(new Font("Arial", Font.BOLD, 16));
        btnCadastro.setFocusPainted(false);
        btnCadastro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(btnCadastro);

        JButton btnEmprestimo = new JButton("Fazer Empréstimo");
        btnEmprestimo.setBounds(60, 450, 280, 40);
        btnEmprestimo.setBackground(new Color(30, 50, 90));
        btnEmprestimo.setForeground(Color.WHITE);
        btnEmprestimo.setFont(new Font("Arial", Font.BOLD, 16));
        btnEmprestimo.setFocusPainted(false);
        btnEmprestimo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btnEmprestimo.setEnabled(false);
        add(btnEmprestimo);

        // ===== BOTÃO CADASTRAR =====
        btnCadastro.addActionListener(e -> {
            try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
                Class.forName("com.mysql.cj.jdbc.Driver");

                String sql = "INSERT INTO colaborador (nome, setor, contato, senha) VALUES (?, ?, ?, ?)";
                PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, txtNome.getText());
                stmt.setString(2, cbClasse.getSelectedItem().toString());
                stmt.setString(3, txtContato.getText());
                stmt.setString(4, new String(txtSenha.getPassword()));
                stmt.executeUpdate();

                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    idColaborador = rs.getInt(1);
                }

                nomeUsuario = txtNome.getText();
                setorUsuario = cbClasse.getSelectedItem().toString();

                JOptionPane.showMessageDialog(null, "Colaborador cadastrado com sucesso!");
                btnEmprestimo.setEnabled(true);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        });

        // ===== BOTÃO FAZER EMPRÉSTIMO =====
        btnEmprestimo.addActionListener(e -> {
            if (idColaborador > 0) {
                new NovoEmprestimo(idColaborador, nomeUsuario, setorUsuario).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Cadastre-se primeiro para fazer um empréstimo!");
            }
        });
    }

    private void estilizarCampo(JTextComponent campo) {
        campo.setBackground(Color.WHITE);
        campo.setForeground(Color.BLACK);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(30, 50, 90), 2, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }
}
