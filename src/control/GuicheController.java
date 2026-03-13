package control;

import model.Onibus;
import model.Status;

public class GuicheController {
    private final Onibus model;

    public GuicheController(Onibus model) {
        this.model = model;
    }

    public void venderPassagem(int numeroAssento) {
    	if (numeroAssento <= 0 || numeroAssento > model.getTotalAssentos()) {
            System.err.println("[CONTROLLER] Erro: Assento inexistente!");
            return;
        }
        System.out.println("[CONTROLLER] Processando venda...");
        model.setStatusAssento(numeroAssento, Status.INDISPONIVEL);
    }


    public void reservarPassagem(int numeroAssento) {
        System.out.println("[CONTROLLER] Processando reserva do assento " + numeroAssento + ".");
        model.setStatusAssento(numeroAssento, Status.RESERVADO);
    }


    public void cancelarOperacao(int numeroAssento) {
        System.out.println("[CONTROLLER] Cancelando operação do assento " + numeroAssento + ".");
        model.setStatusAssento(numeroAssento, Status.DISPONIVEL);
    }
}