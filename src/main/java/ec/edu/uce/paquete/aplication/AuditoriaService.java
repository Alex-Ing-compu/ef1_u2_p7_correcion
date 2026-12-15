package ec.edu.uce.paquete.aplication;

import ec.edu.uce.paquete.domain.model.Auditoria;
import ec.edu.uce.paquete.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AuditoriaService {

    @Inject
    private AuditoriaRepository auditoriaRepository;
    
    public void insetar(Auditoria auditoria) {
        this.auditoriaRepository.insertar(auditoria);

    }
}
