package org.model.arquivo;

import org.view.LeitorArquivo;

public class LeitorTXT implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo de texto: " + caminhoArquivo);
        System.out.println("Conteúdo simulado: \"Olá, este é um arquivo TXT.\"\n");
    }
    @Override
    public String getFormato() {
        return "TXT";
    }
}

