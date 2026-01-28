package src.main.java;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class TicketReader {
    public static String readTicket(String filePath) {
        try {
            // CORREÇÃO: "Paths" em vez de "path"
            Path path = Paths.get(filePath);
            return Files.readString(path);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler o ticket", e);
        }
    }
}