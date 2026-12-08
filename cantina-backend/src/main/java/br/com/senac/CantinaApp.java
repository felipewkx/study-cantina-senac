package br.com.senac;

import br.com.senac.config.ConfiguracaoBanco;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CantinaApp {
    public static void main(String[] args) {
        System.out.println("Pasta de execução: " +
                Path.of("").toAbsolutePath().normalize());

        try (Connection conexao =
                DriverManager.getConnection(ConfiguracaoBanco.URL)) {
            System.out.println("Conexão aberta: " + !conexao.isClosed());
            System.out.println("Banco: " + conexao.getMetaData().getDatabaseProductName());
            System.out.println("URL: " + conexao.getMetaData().getURL());
        } catch (SQLException e) {
            System.err.println("Falha JDBC: " + e.getMessage());
        }
    }
}
