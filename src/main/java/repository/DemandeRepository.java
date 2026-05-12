package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import model.Demande;
import java.util.List;
@Repository
public interface DemandeRepository extends JpaRepository<Demande, Long> {
    

}
