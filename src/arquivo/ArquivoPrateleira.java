package arquivo;

import model.Prateleira;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoPrateleira {

    private static final String ARQUIVO = "prateleiras.txt";

    public static void salvarPrateleira(Prateleira prateleira) {
        try {
            FileWriter fw = new FileWriter(ARQUIVO, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(prateleira.toString());
            bw.newLine();

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Prateleira> listarPrateleiras() {
        List<Prateleira> prateleiras = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return prateleiras;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    prateleiras.add(new Prateleira(linha));
                }
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return prateleiras;
    }

    public static boolean excluirPrateleira(String nomePrateleira) {
        List<Prateleira> prateleiras = listarPrateleiras();
        
        boolean removido = prateleiras.removeIf(p -> p.getNome().equalsIgnoreCase(nomePrateleira));
        
        if (removido) {
            reescreverArquivo(prateleiras);
            return true;
        }
        return false;
    }

    private static void reescreverArquivo(List<Prateleira> prateleiras) {
        try {
            FileWriter fw = new FileWriter(ARQUIVO, false);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Prateleira prateleira : prateleiras) {
                bw.write(prateleira.toString());
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}