package model;

import java.util.EventObject;

public class AssentoEvent extends EventObject {
    private final int numeroAssento;
    private final Status status;

    public AssentoEvent(Object onibus, int numeroAssento, Status status) {
        super(onibus);
        this.numeroAssento = numeroAssento;
        this.status = status;
    }

    public int getNumeroAssento() { return numeroAssento; }
    public Status getStatus() { return status; }
}