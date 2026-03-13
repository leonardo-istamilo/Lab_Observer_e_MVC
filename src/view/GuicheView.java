package view;


import model.AssentoEvent;
import model.AssentoListener;
import control.GuicheController;

public class GuicheView implements AssentoListener {
    private GuicheController controller;

    public GuicheView(GuicheController controller) {
        this.controller = controller;
    }

    @Override
    public void assentoAtualizado(AssentoEvent e) {
        System.out.println("\n[TELA DO GUICHÊ] Assento " + e.getNumeroAssento() + 
                           " atualizado para " + e.getStatus() + ".");
    }

    public void clicarVender(int numero) {
        System.out.println("\n[GUICHÊ] clicou em VENDER assento " + numero);
        controller.venderPassagem(numero);
    }

    public void clicarReservar(int numero) {
        System.out.println("\n[GUICHÊ] clicou em RESERVAR assento " + numero);
        controller.reservarPassagem(numero);
        

    }
    
    public void clicarCancelarOperacao(int numero) {
        System.out.println("\n[GUICHÊ] clicou em LIBERAR assento " + numero);
        controller.cancelarOperacao(numero);
    }
}