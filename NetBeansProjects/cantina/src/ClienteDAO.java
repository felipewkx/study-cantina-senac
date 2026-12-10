import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ClienteDAO {

    private static final String NOME_ARQUIVO = "clientes.csv";
    private static final String SEPARADOR = ";";
    private static final String CABECALHO = "ID;NOME;EMAIL;TELEFONE";

    private final File arquivoCsv;

    public ClienteDAO() {
        this.arquivoCsv = new File(NOME_ARQUIVO);
        criarArquivoSeNaoExistir();
    }

    public String getCaminhoAbsoluto() {
        return arquivoCsv.getAbsolutePath();
    }

    private void criarArquivoSeNaoExistir() {
        try {
            if (!arquivoCsv.exists()) {
                File parent = arquivoCsv.getParentFile();
                if (parent != null && !parent.exists()) {
                    parent.mkdirs();
                }
                try (BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(arquivoCsv), StandardCharsets.UTF_8))) {
                    writer.write(CABECALHO);
                    writer.newLine();
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao inicializar arquivo CSV: " + e.getMessage());
        }
    }

    /**
     * Carrega todos os clientes do CSV em ordem alfabética.
     */
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new ArrayList<>();
        if (!arquivoCsv.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(arquivoCsv), StandardCharsets.UTF_8))) {
            String linha = reader.readLine(); // Pula cabeçalho
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) {
                    continue;
                }
                String[] partes = linha.split(SEPARADOR, -1);
                if (partes.length >= 4) {
                    try {
                        int id = Integer.parseInt(partes[0].trim());
                        String nome = partes[1].trim();
                        String email = partes[2].trim();
                        String telefone = partes[3].trim();
                        lista.add(new Cliente(id, nome, email, telefone));
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Erro ao ler clientes do CSV: " + e.getMessage());
        }

        ordenarPorNome(lista);
        return lista;
    }

    /**
     * Regravação segura com arquivo temporário e substituição atômica.
     */
    public synchronized boolean salvarTodos(List<Cliente> clientes) {
        ordenarPorNome(clientes);

        File arquivoTemp = new File(arquivoCsv.getParent(), "clientes_" + System.currentTimeMillis() + ".tmp");

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivoTemp), StandardCharsets.UTF_8))) {
            writer.write(CABECALHO);
            writer.newLine();

            for (Cliente c : clientes) {
                String linha = String.format("%d%s%s%s%s%s%s",
                        c.getId(),
                        SEPARADOR,
                        limparParaCsv(c.getNome()),
                        SEPARADOR,
                        limparParaCsv(c.getEmail()),
                        SEPARADOR,
                        limparParaCsv(c.getTelefone())
                );
                writer.write(linha);
                writer.newLine();
            }
            writer.flush();
        } catch (Exception e) {
            System.err.println("Erro ao escrever arquivo temporário: " + e.getMessage());
            if (arquivoTemp.exists()) {
                arquivoTemp.delete();
            }
            return false;
        }

        try {
            Path origem = arquivoTemp.toPath();
            Path destino = arquivoCsv.toPath();
            try {
                Files.move(origem, destino, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (Exception exMove) {
                Files.move(origem, destino, StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (Exception e) {
            System.err.println("Erro na substituição atômica do CSV: " + e.getMessage());
            return false;
        }
    }

    private String limparParaCsv(String valor) {
        if (valor == null) return "";
        return valor.replace(";", ",").replace("\n", " ").replace("\r", " ").trim();
    }

    public static void ordenarPorNome(List<Cliente> clientes) {
        if (clientes != null) {
            Collections.sort(clientes, Comparator.comparing(
                    Cliente::getNome,
                    Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
            ));
        }
    }
}