package heitor.dependencyinjecion.service;

import heitor.dependencyinjecion.interfaces.ProcessarPagamento;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class ExempleService {

    private final ProcessarPagamento pagamento;

    public ExempleService(@Qualifier("processarPagamentoPorCartao") ProcessarPagamento pagamento) {
        this.pagamento = pagamento;
    }

    public String performAction() {
        return pagamento.processarPagamento();
    }
}
