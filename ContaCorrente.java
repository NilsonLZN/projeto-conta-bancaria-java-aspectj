// ContaCorrente.java
package banco;

public class ContaCorrente implements Conta {
    private double saldo;
    private final String tipo = "Conta Corrente";

    public ContaCorrente(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    @Override
    public void sacar(double valor) {
        // Esta linha só será executada se o Aspecto permitir (saldo suficiente)
        this.saldo -= valor;
        System.out.printf("  [OPP] Saque de R$%.2f realizado com sucesso na %s.%n", valor, tipo);
    }

    @Override
    public double getSaldo() {
        return this.saldo;
    }

    @Override
    public String getTipo() {
        return this.tipo;
    }
    
    @Override
    public void depositar(double valor) {
        this.saldo += valor;
        System.out.printf("  [OPP] Depósito de R$%.2f realizado com sucesso na %s. Novo saldo: R$%.2f%n", valor, tipo, this.saldo);
    }
}