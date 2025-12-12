import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InicialSwing extends JFrame {

    private JButton btnLogin;
    private JButton btnCadastro;
    private JButton btnSair;
    private JButton btnCadastroUsuario;


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InicialSwing telaInicial = new InicialSwing();
            telaInicial.setVisible(true);
        });
    }

    public InicialSwing() {
        setTitle("Tela Inicial");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(815, 530);
        setLocationRelativeTo(null);
        setLayout(null);

        // Fundo com imagem
        ImageIcon imagemFundo = new ImageIcon("fundoFuncionario.png");
        JLabel fundo = new JLabel(imagemFundo);
        fundo.setBounds(0, 0, 815, 530);
        fundo.setLayout(null);
        setContentPane(fundo);

        Color azulMarinho = new Color(0, 20, 50);
        Color vermelhoBorda = new Color(178, 34, 34);
        Color branco = Color.WHITE;
        Font fonteTitulo = new Font("Arial", Font.BOLD, 28);
        Font fonteBotao = new Font("Segoe UI", Font.BOLD, 16);

    
        JLabel titulo = new JLabel("Sistema de Controle de Ferramentas");
        titulo.setBounds(170, 60, 600, 40);
        titulo.setFont(fonteTitulo);
        titulo.setForeground(branco);
        fundo.add(titulo);

     
        btnLogin = new JButton("Login");
        btnLogin.setBounds(300, 180, 220, 45);
        estiloBotao(btnLogin, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnLogin);

        
        btnCadastroUsuario = new JButton("Cadastrar Funcionário");
        btnCadastroUsuario.setBounds(300, 260, 220, 45);
        estiloBotao(btnCadastroUsuario, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnCadastroUsuario);

        btnCadastro = new JButton("Cadastrar Ferramenta");
        btnCadastro.setBounds(300, 340, 220, 45);
        estiloBotao(btnCadastro, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnCadastro);
      
        btnSair = new JButton("Sair");
        btnSair.setBounds(300, 400, 220, 45);
        estiloBotao(btnSair, azulMarinho, vermelhoBorda, branco, fonteBotao);
        fundo.add(btnSair);
   
        btnLogin.addActionListener(e -> {
        
            Login login = new Login();
            login.setVisible(true);
            dispose();
        });

        btnCadastroUsuario.addActionListener(e -> {
        
            Cadastro_funcionario Cadastro_funcionario = new Cadastro_funcionario();
            Cadastro_funcionario.setVisible(true);
            dispose();
        });


        btnCadastro.addActionListener(e -> {
            Cadastro_Ferramenta cadastro = new Cadastro_Ferramenta();
            cadastro.setVisible(true);
            dispose();
        });

        btnSair.addActionListener(e -> System.exit(0));
    }

   
    private void estiloBotao(JButton botao, Color fundo, Color borda, Color texto, Font fonte) {
        botao.setBackground(fundo);
        botao.setForeground(texto);
        botao.setFont(fonte);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(borda, 2, true));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
