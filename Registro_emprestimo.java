import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Registro_emprestimo extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;
    private JTextField campoPesquisa;
    private JComboBox<String> cbTipoFiltro;
    private JComboBox<String> cbSetorFiltro;
    private TableRowSorter<DefaultTableModel> sorter;

    private static final String URL = "jdbc:mysql://localhost:3306/controle_de_ferramentas";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    public Registro_emprestimo() {
        setTitle("Histórico de Empréstimos");
        setSize(1200, 730);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // === Cores principais ===
        Color azulMarinho = new Color(10, 25, 49);
        Color vermelho = new Color(179, 34, 24);
        Color fundo = new Color(240, 242, 245);
        Color cinzaClaro = new Color(220, 220, 220);

        Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fonteLabel = new Font("Segoe UI", Font.PLAIN, 14);
        Font fonteBotao = new Font("Segoe UI", Font.BOLD, 15);

        getContentPane().setBackground(fundo);


        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(azulMarinho);
        header.setBounds(0, 0, 1200, 100);
        add(header);

        JLabel titulo = new JLabel("HISTÓRICO DE EMPRÉSTIMOS");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(fonteTitulo);
        titulo.setBounds(40, 30, 500, 40);
        header.add(titulo);

        // === Filtros ===
        JLabel lblPesquisa = new JLabel("Nome/ID:");
        lblPesquisa.setBounds(40, 120, 100, 25);
        lblPesquisa.setFont(fonteLabel);
        lblPesquisa.setForeground(azulMarinho);
        add(lblPesquisa);

        campoPesquisa = new JTextField();
        campoPesquisa.setBounds(110, 120, 200, 28);
        campoPesquisa.setFont(fonteLabel);
        campoPesquisa.setBorder(BorderFactory.createLineBorder(azulMarinho, 1, true));
        add(campoPesquisa);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(340, 120, 50, 25);
        lblTipo.setFont(fonteLabel);
        lblTipo.setForeground(azulMarinho);
        add(lblTipo);

        String[] ferramentas = {"Todos", "Furadeira", "Chave", "Martelo", "Alicate", "Trenas",
                "Conjunto de chaves", "Torquímetro", "Macaco", "Manômetro",
                "Alinhador de direção", "Scanner"};
        cbTipoFiltro = new JComboBox<>(ferramentas);
        cbTipoFiltro.setBounds(390, 120, 180, 28);
        cbTipoFiltro.setFont(fonteLabel);
        cbTipoFiltro.setBackground(Color.WHITE);
        cbTipoFiltro.setBorder(BorderFactory.createLineBorder(azulMarinho, 1, true));
        add(cbTipoFiltro);

        JLabel lblSetor = new JLabel("Setor:");
        lblSetor.setBounds(590, 120, 50, 25);
        lblSetor.setFont(fonteLabel);
        lblSetor.setForeground(azulMarinho);
        add(lblSetor);

        String[] setores = {"Todos", "S-1", "S-2", "S-3", "S-4", "S-5", "S-6"};
        cbSetorFiltro = new JComboBox<>(setores);
        cbSetorFiltro.setBounds(640, 120, 100, 28);
        cbSetorFiltro.setFont(fonteLabel);
        cbSetorFiltro.setBackground(Color.WHITE);
        cbSetorFiltro.setBorder(BorderFactory.createLineBorder(azulMarinho, 1, true));
        add(cbSetorFiltro);

        String[] colunas = {"Id", "Colaborador", "Setor", "Ferramenta", "Tipo", "Localização", "Quantidade", "Data Empréstimo"};
        modelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modelo);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.setRowHeight(30);
        tabela.setGridColor(cinzaClaro);
        tabela.setSelectionBackground(new Color(azulMarinho.getRed(), azulMarinho.getGreen(), azulMarinho.getBlue(), 200));
        tabela.setSelectionForeground(Color.WHITE);

        sorter = new TableRowSorter<>(modelo);
        tabela.setRowSorter(sorter);

        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setBackground(azulMarinho);
        cabecalho.setForeground(Color.WHITE);
        cabecalho.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(40, 170, 1110, 420);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(azulMarinho, 2));
        add(scroll);

        JButton btnDeletar = new JButton("Deletar");
        btnDeletar.setBounds(250, 610, 200, 40);
        btnDeletar.setBackground(vermelho);
        btnDeletar.setForeground(Color.WHITE);
        btnDeletar.setFont(fonteBotao);
        btnDeletar.setFocusPainted(false);
        btnDeletar.setBorder(BorderFactory.createEmptyBorder());
        add(btnDeletar);

        JButton btnLer = new JButton("Ler Empréstimos");
        btnLer.setBounds(700, 610, 200, 40);
        btnLer.setBackground(azulMarinho);
        btnLer.setForeground(Color.WHITE);
        btnLer.setFont(fonteBotao);
        btnLer.setFocusPainted(false);
        btnLer.setBorder(BorderFactory.createEmptyBorder());
        add(btnLer);

        ImageIcon iconCasa = new ImageIcon("casa.jpg");
        ImageIcon iconRegistro = new ImageIcon("registro.jpg");
        Image imgCasa = iconCasa.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        Image imgRegistro = iconRegistro.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

        iconCasa = new ImageIcon(imgCasa);
        iconRegistro = new ImageIcon(imgRegistro);


        JButton btnHome = new JButton(" Home", iconCasa);
        btnHome.setBounds(1000, 30, 150, 40);
        btnHome.setFont(fonteBotao);
        btnHome.setForeground(Color.WHITE);
        btnHome.setBackground(azulMarinho);
        btnHome.setBorder(BorderFactory.createLineBorder(vermelho, 2));
        btnHome.setFocusPainted(false);
        btnHome.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnHome.setHorizontalAlignment(SwingConstants.LEFT);
        header.add(btnHome);

        btnLer.addActionListener(e -> carregarInventarioBanco());

        btnDeletar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada >= 0) {
                int id = Integer.parseInt(modelo.getValueAt(linhaSelecionada, 0).toString());
                String nome = modelo.getValueAt(linhaSelecionada, 1).toString();
                int confirmacao = JOptionPane.showConfirmDialog(null,
                        "Deseja deletar o empréstimo do colaborador: " + nome + " (ID: " + id + ")?",
                        "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
                if (confirmacao == JOptionPane.YES_OPTION) {
                    try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
                        String sql = "DELETE FROM emprestimo WHERE id = ?";
                        PreparedStatement stmt = conexao.prepareStatement(sql);
                        stmt.setInt(1, id);
                        int linhasAfetadas = stmt.executeUpdate();
                        if (linhasAfetadas > 0) {
                            modelo.removeRow(linhaSelecionada);
                            JOptionPane.showMessageDialog(null, "Empréstimo deletado com sucesso!");
                        } else {
                            JOptionPane.showMessageDialog(null, "Registro não encontrado no banco.");
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, "Erro ao deletar: " + ex.getMessage());
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Selecione uma linha para deletar.");
            }
        });

        campoPesquisa.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                aplicarFiltros();
            }
        });

        cbTipoFiltro.addActionListener(e -> aplicarFiltros());
        cbSetorFiltro.addActionListener(e -> aplicarFiltros());

        btnHome.addActionListener(e -> {
            new InicialSwing().setVisible(true);
            dispose();
        });
    }

    // === FILTROS ===
    private void aplicarFiltros() {
        RowFilter<DefaultTableModel, Object> rf = new RowFilter<>() {
            @Override
            public boolean include(Entry<? extends DefaultTableModel, ? extends Object> entry) {
                String texto = campoPesquisa.getText().toLowerCase();
                String id = entry.getStringValue(0).toLowerCase();
                String nomeColab = entry.getStringValue(1).toLowerCase();
                String setor = entry.getStringValue(2);
                String tipo = entry.getStringValue(4);

                boolean correspondePesquisa = texto.isEmpty() || id.contains(texto) || nomeColab.contains(texto);
                boolean correspondeTipo = cbTipoFiltro.getSelectedItem().toString().equals("Todos")
                        || tipo.equals(cbTipoFiltro.getSelectedItem().toString());
                boolean correspondeSetor = cbSetorFiltro.getSelectedItem().toString().equals("Todos")
                        || setor.equals(cbSetorFiltro.getSelectedItem().toString());

                return correspondePesquisa && correspondeTipo && correspondeSetor;
            }
        };
        sorter.setRowFilter(rf);
    }

    private void carregarInventarioBanco() {
        try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA)) {
            modelo.setRowCount(0);

            String sql = "SELECT e.id, c.nome AS NomeColaborador, c.setor AS SetorColaborador, " +
                    "f.nome AS NomeFerramenta, f.tipo, f.locacao, f.qtd, e.data_emprestimo " +
                    "FROM emprestimo e " +
                    "JOIN colaborador c ON e.idColaborador = c.idColaborador " +
                    "JOIN ferramentas f ON e.idFerramenta = f.idferr";

            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                modelo.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("NomeColaborador"),
                        rs.getString("SetorColaborador"),
                        rs.getString("NomeFerramenta"),
                        rs.getString("tipo"),
                        rs.getString("locacao"),
                        rs.getInt("qtd"),
                        rs.getString("data_emprestimo")
                });
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar empréstimos: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Registro_emprestimo().setVisible(true));
    }
}
