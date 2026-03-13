package view;

import model.AssentoEvent;
import model.AssentoListener;
import model.Onibus;

public class Quiosque implements AssentoListener {

    @Override
    public void assentoAtualizado(AssentoEvent e) {
	    System.out.println("\n" + "=".repeat(23) + "[ QUIOSQUE ]" + "=".repeat(22));
        
	    Onibus onibus = (Onibus) e.getSource();
        
        onibus.getTodosAssentos().forEach((num, status) -> {
            String destaque = switch (status) {
                case DISPONIVEL -> Cores.VERDE + "LIVRE" + Cores.RESET;
                case RESERVADO -> Cores.AMARELO + "RESERVADO" + Cores.RESET;
                case INDISPONIVEL -> Cores.VERMELHO + "OCUPADO" + Cores.RESET;
            };
            System.out.println("Assento " + num + ": " + destaque);
        });
        System.out.println("=".repeat(57));
    }
}