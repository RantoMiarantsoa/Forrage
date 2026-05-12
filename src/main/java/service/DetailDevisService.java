package service;
import model.Devis;
import repository.DevisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetailDevisService {
    public final DevisRepository detailDevisRepository;

    public DetailDevisService(DevisRepository detailDevisRepository) {
        this.detailDevisRepository = detailDevisRepository;
    }
    public void insererDetailDevis(Devis devis){
        detailDevisRepository.save(devis);
    }
    public void deleteDevis(Long id){
       detailDevisRepository.deleteById(id);
    }
    public List<Devis> getAll(){
      return  detailDevisRepository.findAll();
    }
    public Devis getById(Long id){
        return detailDevisRepository.findById(id).orElse(null);
    }
}
