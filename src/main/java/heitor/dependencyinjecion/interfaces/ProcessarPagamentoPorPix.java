package heitor.dependencyinjecion.interfaces;

import org.springframework.stereotype.Component;

@Component("processarPagamentoPorPix")
public class ProcessarPagamentoPorPix implements ProcessarPagamento {
    @Override
    public String processarPagamento() {
        return "Processando pagamento via Pix...";
    }
}
