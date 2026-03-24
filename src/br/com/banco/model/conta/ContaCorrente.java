package br.com.banco.model.conta;

import br.com.banco.conta.Conta;
import br.com.banco.exception.SaldoInsuficienteException;
import br.com.banco.exception.ValorInvalidoException;
import br.com.banco.model.Cliente;

public class ContaCorrente extends Conta {

    private static final double TAXA_MANUTENCAO = 15.00;
    private static final double LIMITE_ESPECIAL = 500.00;

    private double chequeEspecialUtilizado;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
        this.chequeEspecialUtilizado = 0.0;
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        validarValorPositivo(valor, "saque");

        double saldoDisponivel = getSaldo() + (LIMITE_ESPECIAL - chequeEspecialUtilizado);

        if (valor > saldoDisponivel) {
            throw new SaldoInsuficienteException(
                    String.format("Saldo + limite especial insuficiente! Disponível: R$ %.2f",
                            saldoDisponivel));
        }

        double novoSaldo = getSaldo() - valor;

        if (novoSaldo < 0) {
            chequeEspecialUtilizado += Math.abs(novoSaldo);
        }

        // Usando reflexão para modificar saldo (alternativa seria criar setter protegido)
        try {
            java.lang.reflect.Field field = Conta.class.getDeclaredField("saldo");
            field.setAccessible(true);
            field.set(this, novoSaldo);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar saldo", e);
        }

        System.out.printf("✓ Saque de R$ %.2f realizado com sucesso!%n", valor);
        System.out.printf("  Cheque especial utilizado: R$ %.2f de R$ %.2f%n",
                chequeEspecialUtilizado, LIMITE_ESPECIAL);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.println("│     EXTRATO CONTA CORRENTE          │");
        System.out.println("├──────────────────────────────────────┤");
        super.imprimirInfosComuns();
        System.out.printf("│ Limite Especial: R$ %-21.2f │%n", LIMITE_ESPECIAL);
        System.out.printf("│ Utilizado: R$ %-24.2f │%n", chequeEspecialUtilizado);
        System.out.printf("│ Taxa Manutenção: R$ %-19.2f │%n", TAXA_MANUTENCAO);
        System.out.println("└──────────────────────────────────────┘");
    }

    public double getChequeEspecialUtilizado() {
        return chequeEspecialUtilizado;
    }

    public double getLimiteEspecial() {
        return LIMITE_ESPECIAL;
    }
}