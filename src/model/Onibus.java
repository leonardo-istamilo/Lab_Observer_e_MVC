package model;

import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Onibus {
	private final int totalAssentos;
    private Map<Integer, Status> assentos = new HashMap<>();
    private List<AssentoListener> listeners = new ArrayList<>();
    
    
    public Onibus(int totalAssentos) {
        this.totalAssentos = totalAssentos;
        for (int i = 1; i <= totalAssentos; i++) {
            assentos.put(i, Status.DISPONIVEL);
        }
    }

    public synchronized void addAssentoListener(AssentoListener l) {
    	if(!listeners.contains(l)) {
    		listeners.add(l); 
    		}
    	}

    public synchronized void setStatusAssento(int numero, Status novoStatus) {
        if (numero > 0 && numero <= totalAssentos) {
            assentos.put(numero, novoStatus);
            dispararNotificacao(numero, novoStatus);
        } else {
            System.err.println("[ERRO] Assento " + numero + " é inválido para este ônibus que possui apenas " + this.getTotalAssentos() + " assentos.");
        }
    }

    private void dispararNotificacao(int numero, Status status) {
        AssentoEvent evento = new AssentoEvent(this, numero, status);
        for (AssentoListener l : listeners) {
            l.assentoAtualizado(evento);
        }
    }

	public int getTotalAssentos() {
		return totalAssentos;
	}
	
	public Map<Integer, Status> getTodosAssentos() {
        return Collections.unmodifiableMap(this.assentos);
    }
	
    
}