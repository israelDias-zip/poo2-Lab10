package org.model.arquivo;

import org.view.LeitorArquivo;

public class LeitorJSON implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo JSON: " + caminhoArquivo);
        System.out.println("{ \"nome\": \"Maria\", \"idade\": 30, \"cidade\": \"Rio de Janeiro\" }\n");
    }
    @Override
    public String getFormato() {
        return "JSON";
    }
}
