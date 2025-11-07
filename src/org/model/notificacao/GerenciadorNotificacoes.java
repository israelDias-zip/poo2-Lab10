package org.model.notificacao;

import org.view.Notificavel;

public class GerenciadorNotificacoes {
    public void enviar(Notificavel canal, String mensagem) {
        System.out.println("Usando canal de notificação: " + canal.getClass().getSimpleName());
        canal.enviarNotificacao(mensagem);
        System.out.println();
    }
}

