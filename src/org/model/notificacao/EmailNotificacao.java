package org.model.notificacao;

import org.view.Notificavel;

public class EmailNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }
}

