package br.com.banco.service;

import br.com.banco.conta.Conta;
import br.com.banco.model.Cliente;

import java.util.List;

public class RelatorioService {

    public void gerarExtratoCompleto(Conta conta) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RELATÓRIO COMPLETO DA CONTA");
        System.out.println("=".repeat(50));
        conta.imprimirExtrato();
        System.out.println("=".repeat(50));
    }

    public void gerarRelatorioClientes(List<Cliente> clientes) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RELATÓRIO DE CLIENTES");
        System.out.println("=".repeat(60));

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }

        System.out.printf("Total de clientes: %d%n", clientes.size());
        System.out.println("=".repeat(60));
    }

    public void gerarRelatorioContas(List<Conta> contas) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RELATÓRIO DE CONTAS");
        System.out.println("=".repeat(60));

        double saldoTotal = 0.0;

        for (Conta conta : contas) {
            System.out.printf("Conta %d - %s: R$ %.2f%n",
                    conta.getNumero(),
                    conta.getCliente().getNome(),
                    conta.getSaldo());
            saldoTotal += conta.getSaldo();
        }

        System.out.println("-".repeat(60));
        System.out.printf("Saldo total do banco: R$ %.2f%n", saldoTotal);
        System.out.printf("Total de contas: %d%n", contas.size());
        System.out.println("=".repeat(60));
    }
}