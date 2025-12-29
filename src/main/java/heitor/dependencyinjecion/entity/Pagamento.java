package heitor.dependencyinjecion.entity;

public class Pagamento {

    public void processarPagamentoPorPidx() {
        // Lógica para processar pagamento via Pix
        System.out.println("Processando pagamento via Pix...");
    }

    public void processarPagamentoPorCartao() {
        // Lógica para processar pagamento via Cartão de Crédito
        System.out.println("Processando pagamento via Cartão de Crédito...");
    }

    public void processarPagamentoPorCheck() {
        // Lógica para processar pagamento Pendente
        System.out.println("Processando pagamento Pendente...");
    }
}
