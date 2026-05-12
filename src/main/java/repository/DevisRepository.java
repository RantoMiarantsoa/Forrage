package repository;

import org.springframework.stereotype.Repository;
import model.Devis;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface DevisRepository extends JpaRepository<Devis, Long> {
    
}
