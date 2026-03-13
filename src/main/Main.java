package main;

import model.Onibus;
import view.GuicheView;
import view.PainelCentral;
import view.Quiosque;
import control.GuicheController;

public class Main {
    public static void main(String[] args) {
        Onibus onibus = new Onibus(32);

        GuicheController controller = new GuicheController(onibus);

        PainelCentral painel = new PainelCentral();
        Quiosque quiosque = new Quiosque();
        GuicheView guiche = new GuicheView(controller);

        onibus.addAssentoListener(painel);
        onibus.addAssentoListener(quiosque);
        onibus.addAssentoListener(guiche);

        
        System.out.println("=== SISTEMA RODOVIÁRIO INICIADO ===");
        
        guiche.clicarReservar(12);
        
        System.out.println("\n~~~~~~~~~~~~~~ Próxima operação ~~~~~~~~~~~~~~~~");
        guiche.clicarVender(12);
        
        
        System.out.println("\n~~~~~~~~~~~~~~ Próxima operação ~~~~~~~~~~~~~~~~");
        guiche.clicarVender(2);
        
        
        System.out.println("\n~~~~~~~~~~~~~~ Próxima operação ~~~~~~~~~~~~~~~~");
        guiche.clicarReservar(6);
        
        
        System.out.println("\n~~~~~~~~~~~~~~ Próxima operação ~~~~~~~~~~~~~~~~");
        guiche.clicarCancelarOperacao(6);
        
       
    }
}
