package br.com.banco.conta;

import br.com.banco.exception.SaldoInsuficienteException;
import br.com.banco.exception.ValorInvalidoException;
import br.com.banco.model.Cliente;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Conta {

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final int agencia;
    private final int numero;
    private final Cliente cliente;
    private final LocalDateTime dataAbertura;
    private double saldo;
    private boolean ativa;

    public Conta(Cliente cliente) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.saldo = 0.0;
        this.dataAbertura = LocalDateTime.now();
        this.ativa = true;
    }

    // Métodos de negócio com tratamento de exceções
    public void depositar(double valor) throws ValorInvalidoException {
        validarValorPositivo(valor, "depósito");

        this.saldo += valor;
        System.out.printf("✓ Depósito de R$ %.2f realizado com sucesso!%n", valor);
        registrarLog("DEPÓSITO", valor);
    }

    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        validarValorPositivo(valor, "saque");
        validarSaldoSuficiente(valor);

        this.saldo -= valor;
        System.out.printf("✓ Saque de R$ %.2f realizado com sucesso!%n", valor);
        registrarLog("SAQUE", valor);
    }

    public void transferir(double valor, Conta contaDestino)
            throws SaldoInsuficienteException, ValorInvalidoException {

        validarValorPositivo(valor, "transferência");
        validarSaldoSuficiente(valor);
        validarContaDestino(contaDestino);

        this.saldo -= valor;
        contaDestino.depositar(valor);

        System.out.printf("✓ Transferência de R$ %.2f para conta %d realizada com sucesso!%n",
                valor, contaDestino.getNumero());
        registrarLog("TRANSFERÊNCIA (SAÍDA)", valor);
        contaDestino.registrarLog("TRANSFERÊNCIA (ENTRADA)", valor);
    }

    // Validações privadas
    protected void validarValorPositivo(double valor, String operacao) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException(
                    String.format("Valor inválido para %s: R$ %.2f. O valor deve ser maior que zero.",
                            operacao, valor));
        }
    }

    private void validarSaldoSuficiente(double valor) throws SaldoInsuficienteException {
        if (valor > this.saldo) {
            throw new SaldoInsuficienteException(
                    String.format("Saldo insuficiente! Saldo atual: R$ %.2f, Tentativa de saque: R$ %.2f",
                            this.saldo, valor));
        }
    }

    private void validarContaDestino(Conta contaDestino) throws ValorInvalidoException {
        if (contaDestino == null) {
            throw new ValorInvalidoException("Conta de destino inválida!");
        }

        if (contaDestino.equals(this)) {
            throw new ValorInvalidoException("Não é possível transferir para a mesma conta!");
        }
    }

    // Método para registrar log das operações
    private void registrarLog(String operacao, double valor) {
        System.out.printf("[%s] Operação: %s | Valor: R$ %.2f | Saldo atual: R$ %.2f%n",
                LocalDateTime.now().format(FORMATTER), operacao, valor, this.saldo);
    }

    // Método para desativar conta
    public void desativar() {
        if (this.saldo > 0) {
            System.out.println("⚠ Conta com saldo positivo. Realize o saque total antes de desativar.");
        } else {
            this.ativa = false;
            System.out.println("✓ Conta desativada com sucesso!");
        }
    }

    // Método abstrato
    public abstract void imprimirExtrato();

    // Getters
    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public boolean isAtiva() {
        return ativa;
    }

    // Método protegido para classes filhas
    protected void imprimirInfosComuns() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.printf("║ Titular: %-28s ║%n", cliente.getNome());
        System.out.printf("║ Agência: %-27d ║%n", agencia);
        System.out.printf("║ Conta: %-28d ║%n", numero);
        System.out.printf("║ Saldo: R$ %-24.2f ║%n", saldo);
        System.out.printf("║ Status: %-27s ║%n", ativa ? "ATIVA" : "INATIVA");
        System.out.printf("║ Abertura: %-25s ║%n", dataAbertura.format(FORMATTER));
        System.out.println("╚════════════════════════════════════╝");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conta conta = (Conta) o;
        return agencia == conta.agencia && numero == conta.numero;
    }


    @Override
    public String toString() {
        return String.format("Conta{agencia=%d, numero=%d, cliente=%s, saldo=%.2f, ativa=%s}",
                agencia, numero, cliente.getNome(), saldo, ativa);
    }
}