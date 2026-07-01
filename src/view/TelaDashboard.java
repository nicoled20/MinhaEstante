package view;

import arquivo.ArquivoLivro;
import arquivo.ArquivoPrateleira;
import model.Livro;
import model.Prateleira;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaDashboard extends JFrame {

    private JPanel painelLivrosLendo;
    private JPanel painelListaPrateleiras;
    private final Color ROSA = new Color(201, 144, 144);
    private final Color BEGE = new Color(220, 190, 170); 

    public TelaDashboard() {
        setTitle("Dashboard - Minha Estante");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarDashboard();
        carregarLivrosLendo();
        carregarPrateleiras();

        setVisible(true);
    }

    private void inicializarDashboard() {
        setLayout(new BorderLayout());

        // MENU LATERAL
        JPanel menuLateral = new JPanel();
        menuLateral.setBackground(ROSA);
        menuLateral.setPreferredSize(new Dimension(220, 0));
        menuLateral.setLayout(null);

        JLabel lblPrateleiras = new JLabel("Prateleiras");
        lblPrateleiras.setFont(new Font("Bahnschrift", Font.BOLD, 24));
        lblPrateleiras.setBounds(30, 30, 160, 40);
        menuLateral.add(lblPrateleiras);

        JLabel lblCriarPrateleira = new JLabel("+ Criar nova");
        lblCriarPrateleira.setBounds(30, 80, 150, 30);
        lblCriarPrateleira.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblCriarPrateleira.setCursor(new Cursor(Cursor.HAND_CURSOR));
        menuLateral.add(lblCriarPrateleira);

        painelListaPrateleiras = new JPanel();
        painelListaPrateleiras.setBackground(ROSA);
        painelListaPrateleiras.setLayout(new BoxLayout(painelListaPrateleiras, BoxLayout.Y_AXIS));
        
        JScrollPane scrollPrateleiras = new JScrollPane(painelListaPrateleiras);
        scrollPrateleiras.setBounds(30, 120, 170, 400);
        scrollPrateleiras.setBorder(null);
        scrollPrateleiras.setOpaque(false);
        scrollPrateleiras.getViewport().setOpaque(false);
        scrollPrateleiras.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menuLateral.add(scrollPrateleiras);

        lblCriarPrateleira.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.WHITE); }
            @Override public void mouseExited(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.BLACK); }
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                new DialogNovaPrateleira(TelaDashboard.this, () -> carregarPrateleiras()).setVisible(true);
            }
        });

        add(menuLateral, BorderLayout.WEST);

        // PAINEL CENTRAL PRINCIPAL
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(null);
        painelPrincipal.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Minha Estante");
        lblTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 28));
        lblTitulo.setBounds(40, 20, 300, 40);
        painelPrincipal.add(lblTitulo);

        JButton btnCadastrar = new JButton("Cadastrar novo livro");
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnCadastrar.setBounds(40, 90, 265, 100); 
        btnCadastrar.setBackground(BEGE);
        btnCadastrar.setFocusPainted(false);
        painelPrincipal.add(btnCadastrar);

        JButton btnVerAcervo = new JButton("Meu acervo"); 
        btnVerAcervo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnVerAcervo.setBounds(325, 90, 265, 100);
        btnVerAcervo.setBackground(BEGE);
        btnVerAcervo.setFocusPainted(false);
        painelPrincipal.add(btnVerAcervo);

        JButton btnGerenciarListas = new JButton("Gerenciar prateleiras"); 
        btnGerenciarListas.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnGerenciarListas.setBounds(610, 90, 270, 100);
        btnGerenciarListas.setBackground(BEGE);
        btnGerenciarListas.setFocusPainted(false);
        painelPrincipal.add(btnGerenciarListas);

        JLabel lblLendo = new JLabel("Lendo");
        lblLendo.setFont(new Font("Bahnschrift", Font.BOLD, 22));
        lblLendo.setBounds(40, 230, 200, 30);
        painelPrincipal.add(lblLendo);

        painelLivrosLendo = new JPanel();
        painelLivrosLendo.setBackground(Color.WHITE);
        painelLivrosLendo.setLayout(new GridLayout(0, 3, 20, 20));

        JScrollPane scroll = new JScrollPane(painelLivrosLendo);
        scroll.setBounds(40, 270, 840, 310);
        scroll.setBorder(null);
        painelPrincipal.add(scroll);

        add(painelPrincipal, BorderLayout.CENTER);

        // EVENTOS DOS BOTÕES
        btnCadastrar.addActionListener(e -> {
            new DialogCadastroLivro(this).setVisible(true);
            carregarLivrosLendo();
        });

        btnVerAcervo.addActionListener(e -> {
            new TelaAcervo();
            dispose();
        });

        btnGerenciarListas.addActionListener(e -> {
            new TelaGerenciarPrateleiras(() -> carregarPrateleiras());
        });
    }

    public void carregarPrateleiras() {
        painelListaPrateleiras.removeAll();
        List<Prateleira> prateleiras = ArquivoPrateleira.listarPrateleiras();

        for (Prateleira prateleira : prateleiras) {
            JLabel lblItem = new JLabel(prateleira.getNome());
            lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            lblItem.setForeground(Color.BLACK);
            lblItem.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            lblItem.setCursor(new Cursor(Cursor.HAND_CURSOR));

            lblItem.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.WHITE); }
                @Override public void mouseExited(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.BLACK); }
                @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                    new TelaVisualizarPrateleira(prateleira.getNome());
                }
            });
            painelListaPrateleiras.add(lblItem);
        }
        painelListaPrateleiras.revalidate();
        painelListaPrateleiras.repaint();
    }

    public void carregarLivrosLendo() {
        List<Livro> livrosEmAndamento = ArquivoLivro.filtrarStatus("LENDO");
        painelLivrosLendo.removeAll();
        
        for (Livro libro : livrosEmAndamento) {
            JPanel card = new JPanel();
            card.setPreferredSize(new Dimension(180, 240));
            card.setLayout(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JLabel lblImagem;
            if (libro.getCaminhoCapa() != null && !libro.getCaminhoCapa().isEmpty()) { 
                ImageIcon icon = new ImageIcon(libro.getCaminhoCapa()); 
                Image img = icon.getImage().getScaledInstance(130, 150, Image.SCALE_SMOOTH); 
                lblImagem = new JLabel(new ImageIcon(img)); 
            } else { 
                lblImagem = new JLabel("Sem capa"); 
                lblImagem.setHorizontalAlignment(SwingConstants.CENTER); 
            }
            
            JLabel lblTituloCard = new JLabel(libro.getTitulo()); 
            lblTituloCard.setHorizontalAlignment(SwingConstants.CENTER); 
            lblTituloCard.setFont(new Font("Segoe UI", Font.BOLD, 14));
            
            card.add(lblImagem, BorderLayout.CENTER); 
            card.add(lblTituloCard, BorderLayout.SOUTH); 

            card.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                    new TelaLivro(TelaDashboard.this, libro);
                    carregarLivrosLendo();
                }
            });
            
            painelLivrosLendo.add(card);
        }
        
        painelLivrosLendo.revalidate();
        painelLivrosLendo.repaint();
    }
}