package view;

import model.AssentoEvent;
import model.AssentoListener;
import model.Onibus;

public class PainelCentral implements AssentoListener {
    
	@Override
	public void assentoAtualizado(AssentoEvent e) {
	    System.out.println("\n" + "=".repeat(20) + "[ PAINEL CENTRAL ]" + "=".repeat(20));
	    System.out.println("Legenda:"+ Cores.VERDE + " [Disponível] " + Cores.RESET + Cores.AMARELO + " [Reservado] " + Cores.RESET + Cores.VERMELHO + " [Indisponível] " + Cores.RESET);
        System.out.println();
        
	    Onibus onibus = (Onibus) e.getSource();
	    var todos = onibus.getTodosAssentos();

	    todos.forEach((num, status) -> {
	        String corAnsi = switch (status) {
	            case DISPONIVEL -> Cores.VERDE;
	            case RESERVADO -> Cores.AMARELO;
	            case INDISPONIVEL -> Cores.VERMELHO;
	        };

	        // Imprime o número do assento com a cor correspondente e reseta ao final
	        System.out.print(corAnsi + String.format("[%02d]", num) + Cores.RESET + " ");
	        
	        if (num % 5 == 0) System.out.println(); 
	    });
	    System.out.println();
	    System.out.println("=".repeat(57));
	}
}