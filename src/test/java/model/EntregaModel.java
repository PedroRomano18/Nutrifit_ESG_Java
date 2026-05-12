package model;

import com.google.gson.annotations.Expose;

public class EntregaModel {

    @Expose(serialize = false)
    private int numeroEntrega;

    @Expose
    private int numeroPedido;

    @Expose
    private String nomeEntregador;

    @Expose
    private String statusEntrega;

    @Expose
    private String dataEntrega;

    // ── Getters ──────────────────────────────────────

    public int getNumeroEntrega() {
        return numeroEntrega;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNomeEntregador() {
        return nomeEntregador;
    }

    public String getStatusEntrega() {
        return statusEntrega;
    }

    public String getDataEntrega() {
        return dataEntrega;
    }

    // ── Setters ──────────────────────────────────────

    public void setNumeroEntrega(int numeroEntrega) {
        this.numeroEntrega = numeroEntrega;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public void setNomeEntregador(String nomeEntregador) {
        this.nomeEntregador = nomeEntregador;
    }

    public void setStatusEntrega(String statusEntrega) {
        this.statusEntrega = statusEntrega;
    }

    public void setDataEntrega(String dataEntrega) {
        this.dataEntrega = dataEntrega;
    }
}
