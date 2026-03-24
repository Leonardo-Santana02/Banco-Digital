package br.com.banco.application;

import br.com.banco.model.Cliente;
import br.com.banco.conta.Conta;
import br.com.banco.model.conta.ContaCorrente;
import br.com.banco.model.conta.ContaPoupanca;
import br.com.banco.service.OperacaoBancariaService;
import br.com.banco.service.RelatorioService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║          BANCO DIGITAL - SISTEMA DE CONTAS          ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        // Inicializando serviços
        OperacaoBancariaService operacaoService = new OperacaoBancariaService();
        RelatorioService relatorioService = new RelatorioService();

        // Criando clientes
        Cliente cliente1 = new Cliente("João Silva", "123.456.789-00", "joao@email.com", "(11) 99999-1234");
        Cliente cliente2 = new Cliente("Maria Santos", "987.654.321-00", "maria@email.com", "(11) 88888-5678");

        // Criando contas
        Conta contaCorrente = new ContaCorrente(cliente1);
        Conta contaPoupanca = new ContaPoupanca(cliente2, 15);

        // Listas para relatórios
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(cliente1);
        clientes.add(cliente2);

        List<Conta> contas = new ArrayList<>();
        contas.add(contaCorrente);
        contas.add(contaPoupanca);

        // Realizando operações
        System.out.println(">>> REALIZANDO OPERAÇÕES BANCÁRIAS <<<\n");

        operacaoService.realizarDeposito(contaCorrente, 1000.00);
        operacaoService.realizarSaque(contaCorrente, 200.00);
        operacaoService.realizarTransferencia(contaCorrente, contaPoupanca, 300.00);
        operacaoService.realizarDeposito(contaPoupanca, 500.00);

        // Aplicando rendimento na poupança (demonstração)
        if (contaPoupanca instanceof ContaPoupanca) {
            ((ContaPoupanca) contaPoupanca).aplicarRendimento();
        }

        // Gerando relatórios
        System.out.println("\n>>> GERANDO RELATÓRIOS <<<\n");

        relatorioService.gerarExtratoCompleto(contaCorrente);
        relatorioService.gerarExtratoCompleto(contaPoupanca);

        relatorioService.gerarRelatorioClientes(clientes);
        relatorioService.gerarRelatorioContas(contas);

        // Histórico de operações
        operacaoService.imprimirHistorico();

        // Demonstração de polimorfismo
        System.out.println(">>> DEMONSTRANDO POLIMORFISMO <<<\n");
        processarConta(contaCorrente);
        processarConta(contaPoupanca);

        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║          SISTEMA ENCERRADO COM SUCESSO              ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");
    }

    // Método que demonstra polimorfismo - aceita qualquer tipo de Conta
    public static void processarConta(Conta conta) {
        System.out.printf("Processando conta %d do tipo %s%n",
                conta.getNumero(),
                conta.getClass().getSimpleName());
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());

        // Verificando tipo específico (instanceof)
        if (conta instanceof ContaCorrente) {
            ContaCorrente cc = (ContaCorrente) conta;
            System.out.printf("Limite especial disponível: R$ %.2f%n",
                    cc.getLimiteEspecial() - cc.getChequeEspecialUtilizado());
        } else if (conta instanceof ContaPoupanca) {
            ContaPoupanca cp = (ContaPoupanca) conta;
            System.out.printf("Dia do aniversário da conta: %d%n", cp.getAniversario());
        }

        System.out.println();
    }
}