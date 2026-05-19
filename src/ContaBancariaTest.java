import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContaBancariaTest {

    // --- TESTES DO MÉTODO DE DEPÓSITO ---
    @Test
    void testeDepositarComSucesso() {
        ContaBancaria conta = new ContaBancaria("Matheus", 100.0);
        conta.depositar(50.0);
        assertEquals(150.0, conta.getSaldo()); // Cenário Positivo
    }

    @Test
    void testeDepositarValorInvalido() {
        ContaBancaria conta = new ContaBancaria("Matheus", 100.0);
        assertThrows(IllegalArgumentException.class, () -> conta.depositar(-20.0)); // Cenário Negativo
    }

    // --- TESTES DO MÉTODO DE SAQUE ---
    @Test
    void testeSacarComSucesso() {
        ContaBancaria conta = new ContaBancaria("Matheus", 100.0);
        conta.sacar(40.0);
        assertEquals(60.0, conta.getSaldo()); // Cenário Positivo
    }

    @Test
    void testeSacarSaldoInsuficiente() {
        ContaBancaria conta = new ContaBancaria("Matheus", 100.0);
        assertThrows(IllegalArgumentException.class, () -> conta.sacar(150.0)); // Cenário Negativo
    }

    // --- TESTES DO MÉTODO DE TRANSFERÊNCIA ---
    @Test
    void testeTransferirComSucesso() {
        ContaBancaria contaOrigem = new ContaBancaria("Matheus", 200.0);
        ContaBancaria contaDestino = new ContaBancaria("Fulano", 50.0);

        contaOrigem.transferir(contaDestino, 100.0); // Cenário Positivo

        assertEquals(100.0, contaOrigem.getSaldo());
        assertEquals(150.0, contaDestino.getSaldo());
    }

    @Test
    void testeTransferirSemSaldo() {
        ContaBancaria contaOrigem = new ContaBancaria("Matheus", 30.0);
        ContaBancaria contaDestino = new ContaBancaria("Fulano", 50.0);

        // Cenário Negativo: Não deve deixar transferir mais do que tem
        assertThrows(IllegalArgumentException.class, () -> contaOrigem.transferir(contaDestino, 100.0));
    }
}
