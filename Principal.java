// Principal.java
package banco;

public class Principal {
    public static void main(String[] args) {
        /* Criando contas com saldos diferentes */
        Conta cc = new ContaCorrente(500.00);
        Conta cp = new ContaCorrente(100.00); // Usando ContaCorrente como exemplo de Poupanca

        System.out.println("======================================================================");
        System.out.println("TESTE 1: Saque bem-sucedido (Valor < Saldo)");
        System.out.println("======================================================================");
        // O AOP irá interceptar, verificar saldo (500 > 150) e permitir o saque.
        cc.sacar(150.00);
        System.out.printf("Saldo Final CC: R$%.2f%n%n", cc.getSaldo());

        System.out.println("======================================================================");
        System.out.println("TESTE 2: Saque Bloqueado (Valor > Saldo)");
        System.out.println("======================================================================");
        // O AOP irá interceptar, verificar saldo (100 < 300) e BLOQUEAR o saque.
        cp.sacar(300.00);
        System.out.printf("Saldo Final CP: R$%.2f%n%n", cp.getSaldo());
        
        System.out.println("======================================================================");
        System.out.println("TESTE 3: Segundo Saque (Verificando saldo atualizado)");
        System.out.println("======================================================================");
        // Novo saldo CC é 350. O AOP irá interceptar, verificar saldo (350 > 300) e permitir.
        cc.sacar(300.00);
        System.out.printf("Saldo Final CC: R$%.2f%n", cc.getSaldo());
    }
}