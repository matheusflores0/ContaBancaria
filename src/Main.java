public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULAÇÃO DO SISTEMA BANCÁRIO ===");
        System.out.println("Cenários baseados na classe de testes JUnit\n");

        // --- 1. CENÁRIOS DO MÉTODO: DEPOSITAR ---
        System.out.println("--- [Método 1] Testando Depósito ---");
        ContaBancaria contaDep = new ContaBancaria("Matheus", 100.0);
        System.out.println("Saldo inicial: R$ " + contaDep.getSaldo());

        // Cenário Positivo
        System.out.println("Executando cenário positivo: Depositando R$ 50,00...");
        contaDep.depositar(50.0);
        System.out.println("Saldo após depósito (Esperado 150.0): R$ " + contaDep.getSaldo());

        // Cenário Negativo
        try {
            System.out.println("Executando cenário negativo: Tentando depositar R$ -20,00...");
            contaDep.depositar(-20.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }
        System.out.println("------------------------------------------------\n");


        // --- 2. CENÁRIOS DO MÉTODO: SACAR ---
        System.out.println("--- [Método 2] Testando Saque ---");
        ContaBancaria contaSaque = new ContaBancaria("Matheus", 100.0);
        System.out.println("Saldo inicial: R$ " + contaSaque.getSaldo());

        // Cenário Positivo
        System.out.println("Executando cenário positivo: Sacando R$ 40,00...");
        contaSaque.sacar(40.0);
        System.out.println("Saldo após saque (Esperado 60.0): R$ " + contaSaque.getSaldo());

        // Cenário Negativo
        try {
            System.out.println("Executando cenário negativo: Tentando sacar R$ 150,00 (Acima do saldo)...");
            contaSaque.sacar(150.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }
        System.out.println("------------------------------------------------\n");


        // --- 3. CENÁRIOS DO MÉTODO: TRANSFERIR ---
        System.out.println("--- [Método 3] Testando Transferência ---");
        ContaBancaria contaOrigem = new ContaBancaria("Matheus", 200.0);
        ContaBancaria contaDestino = new ContaBancaria("Fulano", 50.0);
        System.out.println("Saldo inicial Matheus: R$ " + contaOrigem.getSaldo());
        System.out.println("Saldo inicial Fulano: R$ " + contaDestino.getSaldo());

        // Cenário Positivo
        System.out.println("Executando cenário positivo: Transferindo R$ 100,00 de Matheus para Fulano...");
        contaOrigem.transferir(contaDestino, 100.0);
        System.out.println("Novo saldo Matheus (Esperado 100.0): R$ " + contaOrigem.getSaldo());
        System.out.println("Novo saldo Fulano (Esperado 150.0): R$ " + contaDestino.getSaldo());

        // Cenário Negativo
        ContaBancaria contaOrigemSemSaldo = new ContaBancaria("Matheus", 30.0);
        ContaBancaria contaDestinoFulano = new ContaBancaria("Fulano", 50.0);
        try {
            System.out.println("Executando cenário negativo: Tentando transferir R$ 100,00 com apenas R$ 30,00 em conta...");
            contaOrigemSemSaldo.transferir(contaDestinoFulano, 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        System.out.println("\n=== FIM DA SIMULAÇÃO ===");
    }
}