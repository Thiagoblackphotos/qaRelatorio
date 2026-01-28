package src.main.java;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

import java.io.FileOutputStream;
import java.io.IOException;

public class WordGenerator {

    public static void gerar(String conteudo, String nomeArquivo) {
        try (
            XWPFDocument doc = new XWPFDocument();
            FileOutputStream out = new FileOutputStream(nomeArquivo)
        ) {
            // Título
            XWPFParagraph titulo = doc.createParagraph();
            XWPFRun runTitulo = titulo.createRun();
            runTitulo.setText("Relatório de QA - Análise de Ticket");
            runTitulo.setBold(true);
            runTitulo.setFontSize(16);

            // Espaço após o título
            titulo.setSpacingAfter(400);

            // Conteúdo
            // CORREÇÃO: Use System.lineSeparator() para compatibilidade
            String[] linhas = conteudo.split("\\R");
            for (String linha : linhas) {
                if (!linha.trim().isEmpty()) {
                    XWPFParagraph p = doc.createParagraph();
                    XWPFRun run = p.createRun();
                    run.setText(linha);
                    run.setFontSize(11);
                }
            }

            doc.write(out);
            System.out.println("Arquivo gerado: " + nomeArquivo);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar arquivo Word: " + e.getMessage(), e);
        }
    }
}