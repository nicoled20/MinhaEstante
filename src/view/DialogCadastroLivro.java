package view;

import arquivo.ArquivoLivro;
import model.Livro;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DialogCadastroLivro extends JDialog {

    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtPaginas;

    private JButton btnLendo;
    private JButton btnLido;
    private JButton btnAbandonado;

    private JButton btnSelecionarCapa;
    private JButton btnSalvar;
    private JButton btnCancelar;

    private String statusSelecionado = "";
    private String caminhoCapa = "";

    private JFrame telaPai;

    private final Color COR_NORMAL =
            new Color(220, 190, 170);

    private final Color COR_SELECIONADA =
            new Color(180, 140, 120);

    public DialogCadastroLivro(JFrame telaPai) {
        super(telaPai, "Cadastrar Livro", true);
        this.telaPai = telaPai;

        setSize(500, 500);
        setLocationRelativeTo(telaPai); 
        setLayout(null);

        inicializarComponentes();
        configurarEventos();
    }

    private void inicializarComponentes() {

        JLabel lblTitulo = new JLabel("Título");
        lblTitulo.setBounds(30, 20, 100, 30);
        add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(30, 50, 420, 35);
        add(txtTitulo);

        JLabel lblAutor = new JLabel("Autor");
        lblAutor.setBounds(30, 100, 100, 30);
        add(lblAutor);

        txtAutor = new JTextField();
        txtAutor.setBounds(30, 130, 420, 35);
        add(txtAutor);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(30, 180, 100, 30);
        add(lblStatus);

        btnLendo = new JButton("Lendo");
        btnLendo.setBounds(30, 220, 120, 40);
        btnLendo.setBackground(COR_NORMAL);
        add(btnLendo);

        btnLido = new JButton("Lido");
        btnLido.setBounds(170, 220, 120, 40);
        btnLido.setBackground(COR_NORMAL);
        add(btnLido);

        btnAbandonado = new JButton("Abandonado");
        btnAbandonado.setBounds(310, 220, 140, 40);
        btnAbandonado.setBackground(COR_NORMAL);
        add(btnAbandonado);

        JLabel lblCapa = new JLabel("Adicionar capa");
        lblCapa.setBounds(30, 290, 150, 30);
        add(lblCapa);

        btnSelecionarCapa = new JButton("Selecionar");
        btnSelecionarCapa.setBounds(30, 320, 150, 40);
        add(btnSelecionarCapa);

        JLabel lblPaginas = new JLabel("Páginas");
        lblPaginas.setBounds(250, 290, 100, 30);
        add(lblPaginas);

        txtPaginas = new JTextField();
        txtPaginas.setBounds(250, 320, 200, 40);
        add(txtPaginas);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(90, 400, 130, 40);
        btnCancelar.setFont(
        		new Font("Segoe UI", Font.BOLD, 14));
        btnCancelar.setBackground(
        		new Color(163, 163, 163));
        add(btnCancelar);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(260, 400, 130, 40);
        btnSalvar.setFont(
        		new Font("Segoe UI", Font.BOLD, 14));
        btnSalvar.setBackground(
        		new Color(217, 106, 159));
        add(btnSalvar);
    }

    private void configurarEventos() {

        btnLendo.addActionListener(e -> selecionarStatus("LENDO"));

        btnLido.addActionListener(e -> selecionarStatus("LIDO"));

        btnAbandonado.addActionListener(
                e -> selecionarStatus("ABANDONADO"));

        btnSelecionarCapa.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int resultado = chooser.showOpenDialog(this);

            if (resultado == JFileChooser.APPROVE_OPTION) {

                File arquivo = chooser.getSelectedFile();

                caminhoCapa = arquivo.getAbsolutePath();

                btnSelecionarCapa.setText("Capa Selecionada");
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        btnSalvar.addActionListener(e -> salvarLivro());
    }

    private void selecionarStatus(String status) {

        statusSelecionado = status;

        btnLendo.setBackground(COR_NORMAL);
        btnLido.setBackground(COR_NORMAL);
        btnAbandonado.setBackground(COR_NORMAL);

        switch (status) {

            case "LENDO":
                btnLendo.setBackground(COR_SELECIONADA);
                break;

            case "LIDO":
                btnLido.setBackground(COR_SELECIONADA);
                break;

            case "ABANDONADO":
                btnAbandonado.setBackground(COR_SELECIONADA);
                break;
        }
    }

    private void salvarLivro() {

        try {

            String titulo = txtTitulo.getText().trim();
            String autor = txtAutor.getText().trim();

            if (titulo.isEmpty()
                    || autor.isEmpty()
                    || statusSelecionado.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Preencha todos os campos."
                );

                return;
            }

            int paginas =
                    Integer.parseInt(txtPaginas.getText());

            Livro livro = new Livro(
                    titulo,
                    autor,
                    paginas,
                    statusSelecionado,
                    caminhoCapa
            );

            ArquivoLivro.salvarLivro(livro);

            JOptionPane.showMessageDialog(
                    this,
                    "Livro salvo com sucesso!"
            );

            if (telaPai instanceof TelaAcervo) {
                ((TelaAcervo) telaPai).carregarLivros();
            } else if (telaPai instanceof TelaDashboard) {
                ((TelaDashboard) telaPai).carregarLivrosLendo();
            }

            dispose();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Número de páginas inválido."
            );
        }
    }
}