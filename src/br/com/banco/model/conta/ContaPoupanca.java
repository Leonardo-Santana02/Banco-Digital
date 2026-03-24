package br.com.banco.model.conta;

import br.com.banco.conta.Conta;
import br.com.banco.exception.ValorInvalidoException;
import br.com.banco.model.Cliente;

public class ContaPoupanca extends Conta {

    private static final double RENDIMENTO_MENSAL = 0.005; // 0.5% ao mês
    private int aniversario;

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
        this.aniversario = 1; // Dia do aniversário da conta
    }

    public ContaPoupanca(Cliente cliente, int aniversario) {
        super(cliente);
        this.aniversario = aniversario;
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * RENDIMENTO_MENSAL;
        try {
            depositar(rendimento);
            System.out.printf("✓ Rendimento de R$ %.2f aplicado na poupança!%n", rendimento);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro ao aplicar rendimento: " + e.getMessage());
        }
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.println("│     EXTRATO CONTA POUPANÇA          │");
        System.out.println("├──────────────────────────────────────┤");
        super.imprimirInfosComuns();
        System.out.printf("│ Aniversário: Dia %-21d │%n", aniversario);
        System.out.printf("│ Rendimento Mensal: %-17.2f%% │%n", RENDIMENTO_MENSAL * 100);
        System.out.println("└──────────────────────────────────────┘");
    }

    public int getAniversario() {
        return aniversario;
    }
}