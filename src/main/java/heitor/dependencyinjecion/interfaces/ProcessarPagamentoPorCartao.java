package heitor.dependencyinjecion.interfaces;

import org.springframework.stereotype.Component;

@Component("processarPagamentoPorCartao")
public class ProcessarPagamentoPorCartao implements ProcessarPagamento {
    @Override
    public String processarPagamento() {
        return "Processando Pagamento por Cartão de Crédito...";
    }
}
