package src.main.java;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Ler o ticket
            String ticket = TicketReader.readTicket("ticket.txt");
            System.out.println("Ticket lido com sucesso!");
            
            // 2. Construir o prompt
            String prompt = PromptBuilder.buildPrompt(ticket);
            
            // 3. Gerar relatório com IA
            System.out.println("Gerando relatório com IA...");
            String respostaIA = IAClient.gerarRelatorio(prompt);
            System.out.println("Relatório gerado pela IA!");
            
            // 4. Criar documento Word
            WordGenerator.gerar(respostaIA, "relatorio_ticket.docx");
            
            System.out.println("Processo concluído com sucesso!");
            
        } catch (Exception e) {
            System.err.println("Erro no processo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}