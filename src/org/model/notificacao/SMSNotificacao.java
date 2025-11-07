package org.model.notificacao;

import org.view.Notificavel;

public class SMSNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

