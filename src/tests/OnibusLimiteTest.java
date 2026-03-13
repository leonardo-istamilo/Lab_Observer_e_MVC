package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import model.Onibus;
import model.Status;

public class OnibusLimiteTest {

    @Test
    public void testAssentoInvalidoNaoGeraNotificacao() {
        Onibus onibus = new Onibus(40);
        final int[] notificacoes = {0};
        
        onibus.addAssentoListener(e -> notificacoes[0]++);

        onibus.setStatusAssento(41, Status.RESERVADO);

        assertEquals(0, notificacoes[0], "Não deve notificar para assentos inexistentes.");
    }

    @Test
    public void testInicializacaoDeAssentos() {
        Onibus onibus = new Onibus(10);
        assertEquals(10, onibus.getTotalAssentos());
    }
}