import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {

    // Dados do banco
    private static final String URL = "jdbc:mysql://localhost:3306/controle_de_ferramentas";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    public Login() {
        setTitle("Login do Sistema");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ImageIcon imagemFundo = new ImageIcon("fundoFuncionario.png");
        JLabel fundo = new JLabel(imagemFundo);
        fundo.setLayout(null);
        setContentPane(fundo);


        JLabel titulo = new JLabel("Fazer Login");
        titulo.setBounds(310, 50, 300, 40);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        fundo.add(titulo);

        // Usuário
        JLabel labelUsuario = new JLabel("Usuário:");
        labelUsuario.setBounds(120, 150, 100, 30);
        labelUsuario.setForeground(Color.WHITE);
        fundo.add(labelUsuario);

        JTextField campoUsuario = new JTextField();
        campoUsuario.setBounds(200, 150, 250, 35);
        campoUsuario.setFont(new Font("Arial", Font.PLAIN, 16));
        campoUsuario.setForeground(Color.BLACK);
        campoUsuario.setBackground(new Color(230, 240, 255));
        fundo.add(campoUsuario);

        // Senha
        JLabel labelSenha = new JLabel("Senha:");
        labelSenha.setBounds(120, 200, 100, 30);
        labelSenha.setForeground(Color.WHITE);
        fundo.add(labelSenha);

        JPasswordField campoSenha = new JPasswordField();
        campoSenha.setBounds(200, 200, 250, 35);
        campoSenha.setFont(new Font("Arial", Font.PLAIN, 16));
        campoSenha.setForeground(Color.BLACK);
        campoSenha.setBackground(new Color(230, 240, 255));
        fundo.add(campoSenha);

        // Botão Entrar
        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(150, 270, 120, 45);
        btnEntrar.setBackground(new Color(0, 51, 102));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 18));
        btnEntrar.setBorder(BorderFactory.createLineBorder(new Color(128, 0, 0), 3));
        fundo.add(btnEntrar);

        // Botão Cadastrar
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(320, 270, 140, 45);
        btnCadastrar.setBackground(new Color(0, 51, 102));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setFont(new Font("Arial", Font.BOLD, 18));
        btnCadastrar.setBorder(BorderFactory.createLineBorder(new Color(128, 0, 0), 3));
        fundo.add(btnCadastrar);

        // Ação do botão Entrar (com banco)
        btnEntrar.addActionListener(e -> {
            String usuario = campoUsuario.getText();
            String senha = new String(campoSenha.getPassword());

            try (Connection conn = DriverManager.getConnection(URL, USUARIO, SENHA)) {
                String sql = "SELECT idColaborador, nome, setor, podeRequisitar FROM colaborador WHERE nome = ? AND senha = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, usuario);
                stmt.setString(2, senha);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    int id = rs.getInt("idColaborador");
                    String nome = rs.getString("nome");
                    String setor = rs.getString("setor");
                    boolean podeRequisitar = rs.getBoolean("podeRequisitar");

                    if (!podeRequisitar) {
                        JOptionPane.showMessageDialog(this, "Este usuário não tem permissão para requisitar ferramentas.");
                        return;
                    }

                    JOptionPane.showMessageDialog(this, "Login realizado com sucesso!");
                    dispose();
                    new NovoEmprestimo(id, nome, setor).setVisible(true);

                } else {
                    JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos!");
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Erro no banco: " + ex.getMessage());
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}
