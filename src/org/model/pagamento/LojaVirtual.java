package org.model.pagamento;

import org.view.MetodoPagamento;

public class LojaVirtual {
    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("Processando pagamento com " + metodo.getNome() + "...");
        boolean sucesso = metodo.pagar(valor);
        if (sucesso)
            System.out.println("Compra concluída com sucesso!\n");
        else
            System.out.println("Falha ao processar o pagamento.\n");
    }
}
