package service;
import model.Devis;
import repository.DevisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DevisService {
    public final DevisRepository devisRepository;

    public DevisService(DevisRepository devisRepository) {
        this.devisRepository = devisRepository;
    }
    public void insererDevis(Devis devis){
        devisRepository.save(devis);
    }
    public void deleteDevis(Long id){
        devisRepository.deleteById(id);
    }
    public List<Devis> getAll(){
      return  devisRepository.findAll();
    }
    public Devis getById(Long id){
        return devisRepository.findById(id).orElse(null);
    }
}
