package one.digitalinnovation.gof.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ClienteAuditListener {
    private static final Logger log = LoggerFactory.getLogger(ClienteAuditListener.class);

    @EventListener
    public void onClienteModificado(ClienteAuditEvent event) {
        log.info("[OBSERVER - AUDITORIA] Ação: {} | Cliente ID: {} | Nome: {}",
                event.getAcao(),
                event.getCliente().getId(),
                event.getCliente().getNome());
    }
}
