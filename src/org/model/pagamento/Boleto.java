package org.model.pagamento;

import org.view.MetodoPagamento;

public class Boleto implements MetodoPagamento {
    private String codigoBarras;
    private boolean pago;

    @Override
    public boolean pagar(double valor) {
        this.codigoBarras = "34191.79001 01043.510047 91020.150008 4 123400000" + (int) valor;
        this.pago = false;
        System.out.println("Boleto gerado com código: " + codigoBarras);
        System.out.println("Pagamento pendente. Valor: R$" + valor);
        return true;
    }

    @Override
    public String getNome() {
        return "Boleto Bancário";
    }
}

