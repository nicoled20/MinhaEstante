package view;

import arquivo.ArquivoLivro;
import arquivo.ArquivoPrateleira;
import model.Livro;
import model.Prateleira;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DialogNovaPrateleira extends JDialog {

    private JTextField txtNome;
    private JPanel painelLivros;
    private List<JCheckBox> listaCheckBoxes;
    private List<Livro> todosLivros;
    private Runnable aoSalvar;

    public DialogNovaPrateleira(JFrame pai, Runnable aoSalvar) {
        super(pai, "Criar Nova Prateleira", true);
        this.aoSalvar = aoSalvar;
        this.listaCheckBoxes = new ArrayList<>();

        setSize(400, 450);
        setLocationRelativeTo(pai);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        inicializarComponentes();

        setVisible(true);
    }

    private void inicializarComponentes() {
        Color rosa = new Color(201, 144, 144);

        JLabel lblNome = new JLabel("Nome da Prateleira:");
        lblNome.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblNome.setBounds(25, 20, 200, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(25, 45, 330, 35);
        add(txtNome);

        JLabel lblLivros = new JLabel("Selecione os livros para esta prateleira:");
        lblLivros.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblLivros.setBounds(25, 100, 250, 20);
        add(lblLivros);

        painelLivros = new JPanel();
        painelLivros.setBackground(Color.WHITE);
        painelLivros.setLayout(new BoxLayout(painelLivros, BoxLayout.Y_AXIS));

        todosLivros = ArquivoLivro.listarLivros();
        for (Livro livro : todosLivros) {
            JCheckBox chk = new JCheckBox(livro.getTitulo() + " (" + livro.getAutor() + ")");
            chk.setBackground(Color.WHITE);
            chk.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            painelLivros.add(chk);
            listaCheckBoxes.add(chk); 
        }

        JScrollPane scrollLivros = new JScrollPane(painelLivros);
        scrollLivros.setBounds(25, 125, 330, 200);
        scrollLivros.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollLivros);

        JButton btnSalvar = new JButton("Criar nova");
        btnSalvar.setBounds(25, 350, 330, 40);
        btnSalvar.setBackground(rosa);
        btnSalvar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSalvar.setFocusPainted(false);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            String nomeLista = txtNome.getText().trim();

            if (nomeLista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, digite um nome para a prateleira.");
                return;
            }

            Prateleira novaPrateleira = new Prateleira(nomeLista);
            ArquivoPrateleira.salvarPrateleira(novaPrateleira);

            for (int i = 0; i < listaCheckBoxes.size(); i++) {
                if (listaCheckBoxes.get(i).isSelected()) {
                    Livro livroMarcado = todosLivros.get(i);
                    livroMarcado.setPrateleira(nomeLista);
                    ArquivoLivro.atualizarLivro(livroMarcado.getTitulo(), livroMarcado);
                }
            }
            

            UIManager.put("OptionPane.background", Color.WHITE); // Fundo externo
            UIManager.put("Panel.background", Color.WHITE);      // Fundo interno onde fica o texto

            UIManager.put("OptionPane.messageForeground", new Color(60, 60, 60)); // Cinza escuro para melhor leitura
            UIManager.put("OptionPane.messageFont", new Font("Segoe UI", Font.PLAIN, 14));

            JOptionPane.showMessageDialog(this, "Prateleira '" + nomeLista + "' criada com sucesso!");
            
            if (aoSalvar != null) {
                aoSalvar.run();
            }
            
            dispose();
        });
    }
}