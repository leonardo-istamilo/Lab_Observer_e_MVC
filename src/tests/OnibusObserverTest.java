package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.*;


/* 
 * Finalidade: Varificar se o objetos observadores (Listerners) estão observando o Source.
 */

public class OnibusObserverTest {
    private Onibus onibus;
    private int contadorNotificacoes;
    private AssentoEvent ultimoEvento;

    @BeforeEach
    public void setUp() {
        onibus = new Onibus(32);
        contadorNotificacoes = 0;
        ultimoEvento = null;
    }

    @Test
    public void testNotificacaoSimples() {
        onibus.addAssentoListener(e -> {
            contadorNotificacoes++;
            ultimoEvento = e;
        });

        onibus.setStatusAssento(5, Status.RESERVADO);

        assertEquals(1, contadorNotificacoes, "O listener deve ser avisado uma vez.");
        assertNotNull(ultimoEvento);
        assertEquals(5, ultimoEvento.getNumeroAssento());
        assertEquals(Status.RESERVADO, ultimoEvento.getStatus());
    }

    @Test
    public void testMultiplosListenersSimultaneos() {
        onibus.addAssentoListener(e -> contadorNotificacoes++);
        onibus.addAssentoListener(e -> contadorNotificacoes++);
        onibus.addAssentoListener(e -> contadorNotificacoes++);

        onibus.setStatusAssento(12, Status.INDISPONIVEL);

        assertEquals(3, contadorNotificacoes, "Todos os 3 listeners devem receber o broadcast.");
    }

    @Test
    public void testEvitarDuplicidadeDeListeners() {
        AssentoListener listenerUnico = e -> contadorNotificacoes++;

        onibus.addAssentoListener(listenerUnico);
        onibus.addAssentoListener(listenerUnico);

        onibus.setStatusAssento(7, Status.DISPONIVEL);

        assertEquals(1, contadorNotificacoes, "Não deve notificar o mesmo objeto duas vezes.");
    }
}