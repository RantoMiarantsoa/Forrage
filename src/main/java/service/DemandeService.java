package service;

import model.Demande;
import repository.DemandeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandeService {
    private final DemandeRepository demandeRepository;
    
    public DemandeService(DemandeRepository demandeRepository) {
        this.demandeRepository = demandeRepository;
    }

    public void inserer(Demande demande){
        demandeRepository.save(demande);
    }

    public List<Demande> getAll(){
        return demandeRepository.findAll();
    }

    public void updateDemande(Long id , Demande demande){
        if(demandeRepository.existsById(id)){
            demande.setId(id);
            demandeRepository.save(demande);
        }
    }
    public void deleteDemande(long id){
        demandeRepository.deleteById(id);
    }
}
