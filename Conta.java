// Conta.java
package banco;

public interface Conta {
    /**
     * Tenta realizar um saque.
     * Esta é a operação que será interceptada pelo AspectJ.
     */
    void sacar(double valor);

    /**
     * Retorna o saldo atual da conta.
     */
    double getSaldo();
    
    /**
     * Retorna o tipo da conta (para logging).
     */
    String getTipo();
    
    /**
     * Adiciona fundos à conta (para fins de teste).
     */
    void depositar(double valor);
}