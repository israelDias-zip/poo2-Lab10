package org.model.arquivo;

import org.view.LeitorArquivo;

public class LeitorCSV implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo CSV: " + caminhoArquivo);
        System.out.println("Colunas: Nome, Idade, Cidade");
        System.out.println("Linhas: João, 25, São Paulo\n");
    }
    @Override
    public String getFormato() {
        return "CSV";
    }
}

