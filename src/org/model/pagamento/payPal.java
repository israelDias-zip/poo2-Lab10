package org.model.pagamento;

import org.view.MetodoPagamento;

public class payPal implements MetodoPagamento {
    private String email;
    private boolean autenticado;

    public payPal(String email) {
        this.email = email;
        this.autenticado = false;
    }

    public void autenticar(String senha) {
        // Simulação de autenticação
        this.autenticado = true;
        System.out.println("Usuário payPal autenticado com sucesso.");
    }

    @Override
    public boolean pagar(double valor) {
        if (autenticado) {
            System.out.println("Pagamento de R$" + valor + " realizado via payPal.");
            return true;
        } else {
            System.out.println("Falha: usuário payPal não autenticado.");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "payPal";
    }
}

