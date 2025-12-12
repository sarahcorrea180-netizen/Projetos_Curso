import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class NovoEmprestimo extends JFrame {

    private JTable tabelaDisponiveis, tabelaRequisitadas;
    private DefaultTableModel modeloDisponiveis, modeloRequisitadas;
    private JTextField campoCodigo;

    private static final String URL = "jdbc:mysql://localhost:3306/controle_de_ferramentas";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

   
    private int idColaboradorLogado;
    private String nomeColaboradorLogado;
    private String setorColaboradorLogado;

    public NovoEmprestimo(int idColaborador, String nome, String setor) {
        this(); 
        this.idColaboradorLogado = idColaborador;
        this.nomeColaboradorLogado = nome;
        this.setorColaboradorLogado = setor;

        JLabel lblUsuario = new JLabel("Usuário logado: " + nome + " (" + setor + ")");
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 14));
        lblUsuario.setForeground(new Color(33, 150, 243));
        lblUsuario.setBounds(20, 20, 400, 25);
        add(lblUsuario);
    }

    
    public NovoEmprestimo() {
        setTitle("Movimentação de Ferramentas");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        Color fundo = Color.WHITE;
        Color destaque = new Color(0, 31, 63);
        getContentPane().setBackground(fundo);

        JLabel lblCodigo = new JLabel("Código da Ferramenta (opcional):");
        lblCodigo.setBounds(20, 60, 220, 25);
        add(lblCodigo);

        campoCodigo = new JTextField();
        campoCodigo.setBounds(230, 60, 100, 25);
        add(campoCodigo);

        JButton btnProcurar = new JButton("Procurar");
        btnProcurar.setBounds(350, 60, 120, 25);
        btnProcurar.setBackground(destaque);
        btnProcurar.setForeground(Color.WHITE);
        add(btnProcurar);

        String[] colunasDisponiveis = {"Código", "Nome", "Locação", "Quantidade", "Tipo", "Data Aquisição"};
        modeloDisponiveis = new DefaultTableModel(colunasDisponiveis, 0);
        tabelaDisponiveis = new JTable(modeloDisponiveis);
        JScrollPane scrollDisponiveis = new JScrollPane(tabelaDisponiveis);
        scrollDisponiveis.setBounds(20, 100, 940, 180);
        add(scrollDisponiveis);

        String[] colunasReq = {"Código", "Descrição", "Data Requisição", "Quantidade"};
        modeloRequisitadas = new DefaultTableModel(colunasReq, 0);
        tabelaRequisitadas = new JTable(modeloRequisitadas);
        JScrollPane scrollReq = new JScrollPane(tabelaRequisitadas);
        scrollReq.setBounds(20, 320, 940, 180);
        add(scrollReq);

        JButton btnRequisitar = new JButton("Requisitar");
        btnRequisitar.setBounds(200, 520, 150, 30);
        btnRequisitar.setBackground(destaque);
        btnRequisitar.setForeground(Color.WHITE);
        add(btnRequisitar);

        JButton btnDevolver = new JButton("Devolver");
        btnDevolver.setBounds(400, 520, 150, 30);
        btnDevolver.setBackground(destaque);
        btnDevolver.setForeground(Color.WHITE);
        add(btnDevolver);

        JButton btnRegistroEmprestimo = new JButton("Registros");
        btnRegistroEmprestimo.setBounds(600, 520, 150, 30);
        btnRegistroEmprestimo.setBackground(destaque);
        btnRegistroEmprestimo.setForeground(Color.WHITE);
        add(btnRegistroEmprestimo);

        // Ações dos botões
        btnProcurar.addActionListener(e -> carregarFerramentasDisponiveis());
        btnRequisitar.addActionListener(e -> requisitarFerramenta());
        btnDevolver.addActionListener(e -> devolverFerramenta());
        btnRegistroEmprestimo.addActionListener(e -> abrirRegistroEmprestimo());
    }

    private void carregarFerramentasDisponiveis() {
        try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
            modeloDisponiveis.setRowCount(0);
            String codigo = campoCodigo.getText().trim();

            String sql = "SELECT idferr, nome, locacao, Qtd, tipo, dataAquisicao FROM ferramentas WHERE nome LIKE ? OR idferr LIKE ?";
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, "%" + codigo + "%");
            stmt.setString(2, "%" + codigo + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                modeloDisponiveis.addRow(new Object[]{
                        rs.getString("idferr"),
                        rs.getString("nome"),
                        rs.getString("locacao"),
                        rs.getInt("Qtd"),
                        rs.getString("tipo"),
                        rs.getDate("dataAquisicao")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar ferramentas: " + ex.getMessage());
        }
    }

    private void requisitarFerramenta() {
        if (idColaboradorLogado == 0) {
            JOptionPane.showMessageDialog(this, "Usuário não autenticado.");
            return;
        }

        int linha = tabelaDisponiveis.getSelectedRow();
        if (linha >= 0) {
            String codigo = modeloDisponiveis.getValueAt(linha, 0).toString();
            String descricao = modeloDisponiveis.getValueAt(linha, 1).toString();
            int disponivel = Integer.parseInt(modeloDisponiveis.getValueAt(linha, 3).toString());

            String qtdStr = JOptionPane.showInputDialog("Quantidade a requisitar:");
            if (qtdStr != null && !qtdStr.isEmpty()) {
                int qtd = Integer.parseInt(qtdStr);
                if (qtd > 0 && qtd <= disponivel) {
                    modeloRequisitadas.addRow(new Object[]{codigo, descricao, LocalDate.now().toString(), qtd});

                    try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
                        String sql = "INSERT INTO emprestimo (idColaborador, idFerramenta, NomeColaborador, SetorColaborador, data_emprestimo, Qtd) " +
                                     "VALUES (?, ?, ?, ?, NOW(), ?)";
                        PreparedStatement stmt = conexao.prepareStatement(sql);
                        stmt.setInt(1, idColaboradorLogado);
                        stmt.setInt(2, Integer.parseInt(codigo));
                        stmt.setString(3, nomeColaboradorLogado);
                        stmt.setString(4, setorColaboradorLogado);
                        stmt.setInt(5, qtd);
                        stmt.executeUpdate();

                        String updateQtd = "UPDATE ferramentas SET Qtd = Qtd - ? WHERE idferr = ?";
                        PreparedStatement stmtUpdate = conexao.prepareStatement(updateQtd);
                        stmtUpdate.setInt(1, qtd);
                        stmtUpdate.setInt(2, Integer.parseInt(codigo));
                        stmtUpdate.executeUpdate();

                        JOptionPane.showMessageDialog(this, "Ferramenta requisitada com sucesso!");
                        carregarFerramentasDisponiveis();
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Erro ao salvar no banco: " + ex.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Quantidade inválida!");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma ferramenta.");
        }
    }

    private void devolverFerramenta() {
    int linha = tabelaRequisitadas.getSelectedRow();

    if (linha >= 0) {
        
        String codigo = modeloRequisitadas.getValueAt(linha, 0).toString();
        int qtd = Integer.parseInt(modeloRequisitadas.getValueAt(linha, 3).toString());

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
            

            String sqlAtualiza = "UPDATE ferramentas SET Qtd = Qtd + ? WHERE idferr = ?";
            PreparedStatement stmtAtualiza = conexao.prepareStatement(sqlAtualiza);
            stmtAtualiza.setInt(1, qtd);
            stmtAtualiza.setInt(2, Integer.parseInt(codigo));
            stmtAtualiza.executeUpdate();
            String sqlDevolver = "UPDATE emprestimo SET data_devolucao = NOW() " +
                                 "WHERE idColaborador = ? AND idFerramenta = ? AND data_devolucao IS NULL";
            PreparedStatement stmtDevolver = conexao.prepareStatement(sqlDevolver);
            stmtDevolver.setInt(1, idColaboradorLogado);
            stmtDevolver.setInt(2, Integer.parseInt(codigo));
            stmtDevolver.executeUpdate();
            modeloRequisitadas.removeRow(linha);
            carregarFerramentasDisponiveis();

            JOptionPane.showMessageDialog(this, "Ferramenta devolvida com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao devolver ferramenta: " + ex.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(this, "Selecione uma ferramenta para devolver.");
    }
}


    private void abrirRegistroEmprestimo() {
        Registro_emprestimo telaRegistro = new Registro_emprestimo();
        telaRegistro.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
