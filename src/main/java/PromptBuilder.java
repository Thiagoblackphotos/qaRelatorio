package src.main.java;

public class PromptBuilder {
    public static String buildPrompt(String ticketContent) {
        return "Você é um Analista de QA Sênior.\n\n" +
               "Gere um RELATÓRIO TÉCNICO PROFISSIONAL a partir do ticket abaixo.\n\n" +
               "REGRAS:\n" +
               "- Não inventar informações\n" +
               "- Linguagem técnica e objetiva\n" +
               "- Manter termos e valores exatamente como informados\n\n" +
               "ESTRUTURA DO RELATÓRIO:\n" +
               "1. Identificação do Ticket\n" +
               "2. Resumo Executivo\n" +
               "3. Descrição do Problema\n" +
               "4. Análise Técnica\n" +
               "5. Evidências\n" +
               "6. Passos para Reproduzir\n" +
               "7. Resultado Esperado\n" +
               "8. Impacto e Situação Atual\n" +
               "9. Conclusão\n\n" +
               "TICKET:\n" +
               ticketContent;
    }
}