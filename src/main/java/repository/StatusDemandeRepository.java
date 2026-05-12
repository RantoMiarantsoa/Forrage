package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import model.StatusDemande;

@Repository
public interface StatusDemandeRepository extends JpaRepository<StatusDemande,Long>{
    
}
