package one.digitalinnovation.gof.event;

import one.digitalinnovation.gof.model.Cliente;

public class ClienteAuditEvent {
    private final String acao;
    private final Cliente cliente;

    public ClienteAuditEvent(String acao, Cliente cliente) {
        this.acao = acao;
        this.cliente = cliente;
    }

    public String getAcao() { return acao; }
    public Cliente getCliente() { return cliente; }
}
