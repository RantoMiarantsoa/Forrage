package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.Client;
import org.springframework.stereotype.Repository;


@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    

    
}
