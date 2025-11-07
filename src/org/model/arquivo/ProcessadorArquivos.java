package org.model.arquivo;

import org.view.LeitorArquivo;

public class ProcessadorArquivos {
    public void processar(LeitorArquivo leitor, String caminho) {
        System.out.println("Processando arquivo do tipo: " + leitor.getFormato());
        leitor.lerArquivo(caminho);
    }
}

