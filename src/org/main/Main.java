package org.main;

import org.model.arquivo.LeitorCSV;
import org.model.arquivo.LeitorJSON;
import org.model.arquivo.LeitorTXT;
import org.model.arquivo.ProcessadorArquivos;
import org.model.dispositivo.Computador;
import org.model.dispositivo.Impressora;
import org.model.dispositivo.Mouse;
import org.model.dispositivo.Teclado;
import org.model.notificacao.EmailNotificacao;
import org.model.notificacao.GerenciadorNotificacoes;
import org.model.notificacao.PushNotificacao;
import org.model.notificacao.SMSNotificacao;
import org.model.pagamento.Boleto;
import org.model.pagamento.CartaoCredito;
import org.model.pagamento.LojaVirtual;
import org.model.pagamento.payPal;

public class Main {
    public static void main(String[] args) {
        // Exercício 1: Sistema de Pagamento
        LojaVirtual loja = new LojaVirtual();
        CartaoCredito cartao = new CartaoCredito(500);
        payPal paypal = new payPal("usuario@teste.com");
        Boleto boleto = new Boleto();

        paypal.autenticar("senha123");
        loja.processarCompra(200, cartao);
        loja.processarCompra(150, paypal);
        loja.processarCompra(300, boleto);

        // Exercício 2: Dispositivos
        Computador pc = new Computador();
        pc.conectarDispositivo(new Teclado());
        pc.conectarDispositivo(new Mouse());
        pc.conectarDispositivo(new Impressora());

        pc.desconectarDispositivo(new Mouse());

        // Exercício 3: Notificações
        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();
        gerenciador.enviar(new EmailNotificacao(), "Bem-vindo ao sistema!");
        gerenciador.enviar(new SMSNotificacao(), "Seu pedido foi enviado.");
        gerenciador.enviar(new PushNotificacao(), "Nova mensagem recebida.");

        // Exercício 4: Leitores de Arquivos
        ProcessadorArquivos processador = new ProcessadorArquivos();
        processador.processar(new LeitorTXT(), "documento.txt");
        processador.processar(new LeitorCSV(), "dados.csv");
        processador.processar(new LeitorJSON(), "usuario.json");
    }
}
