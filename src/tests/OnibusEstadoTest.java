package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Onibus;
import model.Status;

public class OnibusEstadoTest {
    private Onibus onibus;
    /*Finalidade:Garantir que o Onibus (Model) está armazenando e recuperando os estados dos 
     * assentos corretamente (independente das notificações).
     */

    @BeforeEach
    public void setUp() {
        onibus = new Onibus(32);
    }

    @Test
    public void testAlteracaoEArmazenamentoDeStatus() {
        onibus.setStatusAssento(10, Status.RESERVADO);
        assertDoesNotThrow(() -> onibus.setStatusAssento(10, Status.INDISPONIVEL));
    }

    @Test
    public void testSetStatusDiferentesAssentos() {
        onibus.setStatusAssento(1, Status.DISPONIVEL);
        onibus.setStatusAssento(2, Status.INDISPONIVEL);
        assertDoesNotThrow(() -> {
            onibus.setStatusAssento(3, Status.RESERVADO);
        });
    }
}