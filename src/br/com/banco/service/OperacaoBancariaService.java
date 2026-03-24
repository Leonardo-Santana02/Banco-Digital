package br.com.banco.service;

import br.com.banco.conta.Conta;
import br.com.banco.exception.SaldoInsuficienteException;
import br.com.banco.exception.ValorInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class OperacaoBancariaService {

    private List<String> historicoOperacoes;

    public OperacaoBancariaService() {
        this.historicoOperacoes = new ArrayList<>();
    }

    public void realizarDeposito(Conta conta, double valor) {
        try {
            conta.depositar(valor);
            historicoOperacoes.add(String.format("Depósito: R$ %.2f na conta %d", valor, conta.getNumero()));
        } catch (ValorInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    public void realizarSaque(Conta conta, double valor) {
        try {
            conta.sacar(valor);
            historicoOperacoes.add(String.format("Saque: R$ %.2f da conta %d", valor, conta.getNumero()));
        } catch (SaldoInsuficienteException | ValorInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    public void realizarTransferencia(Conta contaOrigem, Conta contaDestino, double valor) {
        try {
            contaOrigem.transferir(valor, contaDestino);
            historicoOperacoes.add(String.format("Transferência: R$ %.2f da conta %d para conta %d",
                    valor, contaOrigem.getNumero(), contaDestino.getNumero()));
        } catch (SaldoInsuficienteException | ValorInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    public void imprimirHistorico() {
        System.out.println("\n=== HISTÓRICO DE OPERAÇÕES ===");
        if (historicoOperacoes.isEmpty()) {
            System.out.println("Nenhuma operação realizada.");
        } else {
            for (int i = 0; i < historicoOperacoes.size(); i++) {
                System.out.printf("%d. %s%n", i + 1, historicoOperacoes.get(i));
            }
        }
        System.out.println("=============================\n");
    }
}