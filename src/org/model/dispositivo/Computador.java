package org.model.dispositivo;

import org.view.DispositivoConectavel;

public class Computador {
    public void conectarDispositivo(DispositivoConectavel dispositivo) {
        dispositivo.conectar();
        System.out.println(dispositivo.getTipo() + " agora está ativo.\n");
    }

    public void desconectarDispositivo(DispositivoConectavel dispositivo) {
        dispositivo.desconectar();
        System.out.println(dispositivo.getTipo() + " foi removido.\n");
    }
}

