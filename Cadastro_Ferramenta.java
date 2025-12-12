import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.*;

public class Cadastro_Ferramenta extends JFrame {
    private static final String URL = "jdbc:mysql://localhost:3306/controle_de_ferramentas";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private JTextField nome;
    private JComboBox<String> cbTipo;
    private JComboBox<String> cbSetor;
    private JTextField dataAquisicao;
    private JTextField Qtd;
    private JButton btnCadastro;
    private JButton btnVoltarInicio;

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            Cadastro_Ferramenta telaCadastro = new Cadastro_Ferramenta();
            telaCadastro.setVisible(true);
        });
    }

    public Cadastro_Ferramenta() {
        setTitle("Cadastro de Ferramentas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 540);
        setLayout(null);
        setLocationRelativeTo(null);

        // ===== Cores e fontes =====
        Color azulMarinho = new Color(0, 20, 50);
        Color vermelhoBorda = new Color(178, 34, 34);
        Color branco = Color.WHITE;
        Font fonteLabel = new Font("Segoe UI", Font.BOLD, 16);
        Font fonteCampo = new Font("Segoe UI", Font.PLAIN, 15);
        Font fonteBotao = new Font("Segoe UI", Font.BOLD, 16);
        Font fonteTitulo = new Font("Segoe UI Semibold", Font.BOLD, 28);

        // ===== Fundo =====
        ImageIcon imagemFundo = new ImageIcon("fundoFuncionario.png");
        JLabel fundo = new JLabel(imagemFundo);
        fundo.setBounds(0, 0, 820, 540);
        fundo.setLayout(null);
        setContentPane(fundo);

        // ===== Título =====
        JLabel titulo = new JLabel("Cadastro de Ferramenta", SwingConstants.CENTER);
        titulo.setBounds(0, 40, 820, 50);
        titulo.setFont(fonteTitulo);
        titulo.setForeground(Color.WHITE);
        fundo.add(titulo);

        // ===== Campos =====
        JLabel txtNome = new JLabel("Nome:");
        txtNome.setBounds(200, 120, 120, 30);
        txtNome.setForeground(branco);
        txtNome.setFont(fonteLabel);
        fundo.add(txtNome);

        nome = new JTextField();
        nome.setBounds(350, 120, 250, 35);
        nome.setFont(fonteCampo);
        nome.setBackground(Color.WHITE);
        nome.setBorder(BorderFactory.createLineBorder(vermelhoBorda, 1, true));
        fundo.add(nome);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(200, 170, 120, 30);
        lblTipo.setForeground(branco);
        lblTipo.setFont(fonteLabel);
        fundo.add(lblTipo);

        String[] ferramentas = {"Furadeira", "Chave", "Martelo", "Alicate", "Trenas",
                "Conjunto de chaves", "Torquímetro", "Macaco", "Manômetro",
                "Alinhador de direção", "Scanner", "Parafusos"};
        cbTipo = new JComboBox<>(ferramentas);
        cbTipo.setBounds(350, 170, 250, 35);
        cbTipo.setFont(fonteCampo);
        cbTipo.setBackground(Color.WHITE);
        cbTipo.setBorder(BorderFactory.createLineBorder(vermelhoBorda, 1, true));
        fundo.add(cbTipo);

        JLabel lblSetor = new JLabel("Setor:");
        lblSetor.setBounds(200, 220, 120, 30);
        lblSetor.setForeground(branco);
        lblSetor.setFont(fonteLabel);
        fundo.add(lblSetor);

        String[] setores = {"S-1", "S-2", "S-3", "S-4", "S-5", "S-6"};
        cbSetor = new JComboBox<>(setores);
        cbSetor.setBounds(350, 220, 250, 35);
        cbSetor.setFont(fonteCampo);
        cbSetor.setBackground(Color.WHITE);
        cbSetor.setBorder(BorderFactory.createLineBorder(vermelhoBorda, 1, true));
        fundo.add(cbSetor);

        JLabel txtQtd = new JLabel("Quantidade:");
        txtQtd.setBounds(200, 270, 140, 30);
        txtQtd.setForeground(branco);
        txtQtd.setFont(fonteLabel);
        fundo.add(txtQtd);

        Qtd = new JTextField();
        Qtd.setBounds(350, 270, 60, 35);
        Qtd.setFont(fonteCampo);
        Qtd.setBackground(Color.WHITE);
        Qtd.setBorder(BorderFactory.createLineBorder(vermelhoBorda, 1, true));
        fundo.add(Qtd);

        JLabel txtDataAquisicao = new JLabel("Data Aquisição:");
        txtDataAquisicao.setBounds(200, 320, 150, 30);
        txtDataAquisicao.setForeground(branco);
        txtDataAquisicao.setFont(fonteLabel);
        fundo.add(txtDataAquisicao);

        dataAquisicao = new JTextField("Ex: 2025-09-08");
        dataAquisicao.setForeground(Color.GRAY);
        dataAquisicao.setBounds(350, 320, 250, 35);
        dataAquisicao.setFont(fonteCampo);
        dataAquisicao.setBackground(Color.WHITE);
        dataAquisicao.setBorder(BorderFactory.createLineBorder(vermelhoBorda, 1, true));
        fundo.add(dataAquisicao);

        dataAquisicao.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (dataAquisicao.getText().equals("Ex: 2025-09-08")) {
                    dataAquisicao.setText("");
                    dataAquisicao.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (dataAquisicao.getText().isEmpty()) {
                    dataAquisicao.setText("Ex: 2025-09-08");
                    dataAquisicao.setForeground(Color.GRAY);
                }
            }
        });

        // ===== Botões alinhados =====
        btnCadastro = new JButton("Cadastrar");
        btnCadastro.setBounds(250, 420, 150, 40);
        estiloBotao(btnCadastro, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnCadastro);

        btnVoltarInicio = new JButton("Início");
        btnVoltarInicio.setBounds(430, 420, 150, 40);
        estiloBotao(btnVoltarInicio, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnVoltarInicio);

        // ===== Ações =====
        btnCadastro.addActionListener(e -> cadastrarFerramenta());
        btnVoltarInicio.addActionListener(e -> {
            InicialSwing controle = new InicialSwing();
            controle.setVisible(true);
            dispose();
        });
    }

    private void estiloBotao(JButton botao, Color fundo, Color borda, Color texto, Font fonte) {
        botao.setBackground(fundo);
        botao.setForeground(texto);
        botao.setFont(fonte);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(borda, 2, true));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void cadastrarFerramenta() {
        Connection conexao = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);

            String sql = "INSERT INTO ferramentas (nome, tipo, locacao, dataAquisicao, Qtd) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, nome.getText());
            stmt.setString(2, cbTipo.getSelectedItem().toString());
            stmt.setString(3, cbSetor.getSelectedItem().toString());
            stmt.setString(4, dataAquisicao.getText());
            stmt.setString(5, Qtd.getText());

            stmt.executeUpdate();
            stmt.close();

            JOptionPane.showMessageDialog(null, "Ferramenta cadastrada com sucesso!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        } finally {
            try {
                if (conexao != null) conexao.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            nome.setText("");
            cbTipo.setSelectedIndex(0);
            cbSetor.setSelectedIndex(0);
            dataAquisicao.setText("Ex: 2025-09-08");
            dataAquisicao.setForeground(Color.GRAY);
            Qtd.setText("");
        }
    }
}
