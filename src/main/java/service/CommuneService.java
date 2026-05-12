package service;

import org.springframework.stereotype.Service;
import repository.CommuneRepository;
import model.Commune;
import java.util.List;

@Service
public class CommuneService {
    private final CommuneRepository communeRepository;

    public CommuneService(CommuneRepository communeRepository) {
        this.communeRepository = communeRepository;
    }

    public void inserer(Commune commune) {
        communeRepository.save(commune);
    }

    public List<Commune> getAll() {
        return communeRepository.findAll();
    }

    public Commune getById(Long id) {
        return communeRepository.findById(id).orElse(null);
    }

}
