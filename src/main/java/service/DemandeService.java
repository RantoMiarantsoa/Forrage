package service;

import model.Demande;
import model.StatusDemande;
import model.Statut;
import repository.DemandeRepository;
import repository.StatusDemandeRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DemandeService {
    private final DemandeRepository demandeRepository;
    private final StatusDemandeRepository statusDemandeRepository;

    public DemandeService(DemandeRepository demandeRepository, StatusDemandeRepository statusDemandeRepository) {
        this.demandeRepository = demandeRepository;
        this.statusDemandeRepository = statusDemandeRepository;
    }

    public void inserer(Demande demande) {
        Demande savedDemande = demandeRepository.save(demande);

      
        StatusDemande initialStatus = new StatusDemande();
        initialStatus.setDemande(savedDemande);
        initialStatus.setIdStatus(Statut.CREER.getNumero());
        initialStatus.setDateStatus(LocalDateTime.now());
        statusDemandeRepository.save(initialStatus);
    }

    public List<Demande> getAll() {
        return demandeRepository.findAll();
    }

    public void updateDemande(Long id, Demande demande) {
        if (demandeRepository.existsById(id)) {
            demande.setId(id);
            demandeRepository.save(demande);
        }
    }

    public void deleteDemande(long id) {
        demandeRepository.deleteById(id);
    }

    public Demande getById(long id) {
        return demandeRepository.findById(id).orElse(null);
    }
}
