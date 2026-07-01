package view;

import arquivo.ArquivoLivro;
import model.Livro;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaVisualizarPrateleira extends JFrame {

    private JPanel painelLivros;
    private final Color ROSA = new Color(201, 144, 144);

    public TelaVisualizarPrateleira(String nomePrateleira) {
        setTitle("Prateleira - " + nomePrateleira);
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(null);
        painelPrincipal.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Prateleira: " + nomePrateleira);
        lblTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 28));
        lblTitulo.setBounds(40, 20, 600, 40);
        painelPrincipal.add(lblTitulo);

        painelLivros = new JPanel();
        painelLivros.setBackground(Color.WHITE);
        painelLivros.setLayout(new GridLayout(0, 4, 20, 20)); 

        JScrollPane scroll = new JScrollPane(painelLivros);
        scroll.setBounds(40, 90, 900, 480);
        scroll.setBorder(null);

        scroll.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override protected JButton createDecreaseButton(int orientation) { return new JButton(); }
            @Override protected JButton createIncreaseButton(int orientation) { return new JButton(); }
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = ROSA;
                this.trackColor = new Color(245, 245, 245);
            }
        });
        painelPrincipal.add(scroll);
        add(painelPrincipal);

        List<Livro> livrosDaLista = ArquivoLivro.filtrarPorPrateleira(nomePrateleira);
        mostrarLivros(livrosDaLista);

        setVisible(true);
    }

    private void mostrarLivros(List<Livro> livros) {
        painelLivros.removeAll();
        for (Livro livro : livros) {
            JPanel card = criarCardLivro(livro);
            painelLivros.add(card);
        }
        painelLivros.revalidate();
        painelLivros.repaint();
    }

    private JPanel criarCardLivro(Livro livro) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(180, 240));
        card.setLayout(new BorderLayout());
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblImagem;
        if (livro.getCaminhoCapa() != null && !livro.getCaminhoCapa().isEmpty()) { 
            ImageIcon icon = new ImageIcon(livro.getCaminhoCapa()); 
            Image img = icon.getImage().getScaledInstance(130, 150, Image.SCALE_SMOOTH); 
            lblImagem = new JLabel(new ImageIcon(img)); 
        } else { 
            lblImagem = new JLabel("Sem capa"); 
            lblImagem.setHorizontalAlignment(SwingConstants.CENTER); 
        }
        
        JLabel lblTituloCard = new JLabel(livro.getTitulo()); 
        lblTituloCard.setHorizontalAlignment(SwingConstants.CENTER); 
        
        card.add(lblImagem, BorderLayout.CENTER); 
        card.add(lblTituloCard, BorderLayout.SOUTH); 

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                new TelaLivro(TelaVisualizarPrateleira.this, livro);
            }
        });

        return card;
    }
}
