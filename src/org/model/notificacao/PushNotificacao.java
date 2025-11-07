package org.model.notificacao;

import org.view.Notificavel;

public class PushNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando notificação push: " + mensagem);
    }
}
