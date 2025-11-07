package org.model.pagamento;

import org.view.MetodoPagamento;

public class CartaoCredito implements MetodoPagamento {
    private double limite;

    public CartaoCredito(double limite) {
        this.limite = limite;
    }

    @Override
    public boolean pagar(double valor) {
        if (valor <= limite) {
            limite -= valor;
            System.out.println("Pagamento de R$" + valor + " realizado com sucesso via Cartão de Crédito.");
            return true;
        } else {
            System.out.println("Pagamento negado. Limite insuficiente.");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "Cartão de Crédito";
    }
}

