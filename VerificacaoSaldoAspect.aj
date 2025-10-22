package aspectos;

import banco.Conta;

public aspect VerificacaoSaldoAspect {

    
     /* Define um Pointcut que intercepta qualquer chamada ao método sacar(double) em qualquer objeto que implemente a interface Conta.
     'target(conta)' e 'args(valor)' ligam (bind) a instância da conta e o valor do saque. */
	
	pointcut saqueEmConta(Conta conta, double valor):
		execution(void banco.Conta+.sacar(double)) && target(conta) && args(valor);

    //Advice 'around' para verificar o saldo e gerar o log de erro/sucesso.

    Object around(Conta conta, double valor): saqueEmConta(conta, valor) {        
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("[AOP - VERIFICAÇÃO] Solicitado saque de R$%.2f na %s (Saldo atual: R$%.2f).%n", valor, conta.getTipo(), conta.getSaldo());

        // Lógica de verificação do cross-cutting concern
        if (conta.getSaldo() >= valor) {
            // Saldo suficiente, permite a execução do método original (OOP)
            System.out.println("[LOG SUCESSO] Saldo OK. Prosseguindo com a operação (proceed).");
            // 'proceed' executa o método 'sacar' original
            return proceed(conta, valor); 
        } else {
            // Saldo insuficiente, gera o log de ERRO e BLOQUEIA a operação (não chama proceed)
            System.err.printf("[LOG ERRO] SALDO INSUFICIENTE: Transação bloqueada na %s. Falta R$%.2f.%n", conta.getTipo(), (valor - conta.getSaldo()));
            
            // Retorna (sem chamar proceed), impedindo que o saque seja efetuado
            return null; 
        }
    }
}