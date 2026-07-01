package arquivo;

import model.Livro;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoLivro {

    private static final String ARQUIVO = "livros.txt";

    public static void salvarLivro(Livro livro) {
        try {
            FileWriter fw = new FileWriter(ARQUIVO, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(livro.getTitulo() + ";" +
                     livro.getAutor() + ";" +
                     livro.getPaginas() + ";" +
                     livro.getStatus() + ";" +
                     livro.getCaminhoCapa() + ";" +
                     livro.getPrateleira());
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Livro> listarLivros() {
        List<Livro> livros = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) return livros;

        try {
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                if (dados.length >= 5) {
                    String prateleira = (dados.length == 6) ? dados[5] : "Nenhuma";
                    
                    livros.add(new Livro(
                        dados[0], 
                        dados[1], 
                        Integer.parseInt(dados[2]), 
                        dados[3], 
                        dados[4], 
                        prateleira
                    ));
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return livros;
    }

    public static void atualizarLivro(String tituloAntigo, Livro livroAtualizado) {
        List<Livro> todosLivros = listarLivros();
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, false));
            for (Livro l : todosLivros) {
                Livro livroParaSalvar = l.getTitulo().equalsIgnoreCase(tituloAntigo) ? livroAtualizado : l;
                bw.write(livroParaSalvar.getTitulo() + ";" +
                         livroParaSalvar.getAutor() + ";" +
                         livroParaSalvar.getPaginas() + ";" +
                         livroParaSalvar.getStatus() + ";" +
                         livroParaSalvar.getCaminhoCapa() + ";" +
                         livroParaSalvar.getPrateleira());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void excluirLivro(String titulo) {
        List<Livro> todosLivros = listarLivros();
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, false));
            for (Livro l : todosLivros) {
                if (!l.getTitulo().equalsIgnoreCase(titulo)) {
                    bw.write(l.getTitulo() + ";" +
                             l.getAutor() + ";" +
                             l.getPaginas() + ";" +
                             l.getStatus() + ";" +
                             l.getCaminhoCapa() + ";" +
                             l.getPrateleira());
                    bw.newLine();
                }
            }
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Livro> filtrarStatus(String status) {
        List<Livro> filtrados = new ArrayList<>();
        for (Livro l : listarLivros()) {
            if (l.getStatus().equalsIgnoreCase(status)) filtrados.add(l);
        }
        return filtrados;
    }

    public static List<Livro> filtrarPorPrateleira(String nomePrateleira) {
        List<Livro> filtrados = new ArrayList<>();
        for (Livro l : listarLivros()) {
            if (l.getPrateleira().equalsIgnoreCase(nomePrateleira)) {
                filtrados.add(l);
            }
        }
        return filtrados;
    }

    public static List<Livro> buscarPorTitulo(String texto) {
        List<Livro> filtrados = new ArrayList<>();
        for (Livro l : listarLivros()) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) filtrados.add(l);
        }
        return filtrados;
    }
}
