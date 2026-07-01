package view;

import arquivo.ArquivoPrateleira;
import model.Prateleira;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaGerenciarPrateleiras extends JFrame {

    private JPanel painelListas;
    private Runnable aoAtualizar;

    public TelaGerenciarPrateleiras(Runnable aoAtualizar) {
        this.aoAtualizar = aoAtualizar;
        setTitle("Gerenciar Minhas Prateleiras");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Gerenciar Prateleiras", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        painelListas = new JPanel();
        painelListas.setLayout(new BoxLayout(painelListas, BoxLayout.Y_AXIS));
        painelListas.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(painelListas);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        painelPrincipal.add(scroll, BorderLayout.CENTER);

        carregarInterfaceListas();

        add(painelPrincipal);
        setVisible(true);
    }

    private void carregarInterfaceListas() {
        painelListas.removeAll();
        List<Prateleira> prateleiras = ArquivoPrateleira.listarPrateleiras();

        for (Prateleira p : prateleiras) {
            JPanel linha = new JPanel(new BorderLayout());
            linha.setMaximumSize(new Dimension(500, 45));
            linha.setBackground(new Color(248, 248, 248));
            linha.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));

            JLabel lblNome = new JLabel(p.getNome());
            lblNome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            linha.add(lblNome, BorderLayout.WEST);

            JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
            painelBotoes.setOpaque(false);

            JButton btnVer = new JButton("Ver");
            btnVer.setBounds(480, 500, 160, 40);
            btnVer.setBackground(new Color(217, 106, 159));
            btnVer.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btnVer.setFocusPainted(false);
            btnVer.addActionListener(e -> new TelaVisualizarPrateleira(p.getNome()));

            JButton btnExcluir = new JButton("Excluir");
            btnExcluir.setBackground(new Color(211, 87, 87));
            btnExcluir.setForeground(Color.WHITE);
            btnExcluir.setFocusPainted(false);
            
            btnExcluir.addActionListener(e -> {
                int conf = JOptionPane.showConfirmDialog(
                        this, 
                        "Tem certeza que deseja apagar a prateleira \"" + p.getNome() + "\"? Os livros não serão apagados.", 
                        "Confirmar Exclusão", 
                        JOptionPane.YES_NO_OPTION
                );
                
                if (conf == JOptionPane.YES_OPTION) {
                    boolean sucesso = ArquivoPrateleira.excluirPrateleira(p.getNome());
                    
                    if (sucesso) {
                        JOptionPane.showMessageDialog(this, "Prateleira excluída.");
                        carregarInterfaceListas(); 
                        
                        if (aoAtualizar != null) {
                            aoAtualizar.run(); 
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Erro ao tentar excluir a prateleira.", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            painelBotoes.add(btnVer);
            painelBotoes.add(btnExcluir);
            linha.add(painelBotoes, BorderLayout.EAST);

            painelListas.add(linha);
            painelListas.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        painelListas.revalidate();
        painelListas.repaint();
    }
}