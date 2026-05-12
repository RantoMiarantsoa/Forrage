package repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import model.DetailDevis;

@Repository
public interface DetailDevisRepository extends JpaRepository<DetailDevis, Long> {

    

    
}
