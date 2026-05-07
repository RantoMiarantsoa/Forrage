package service;

import org.springframework.stereotype.Service;
import model.Client;
import repository.ClientRepository;

@Service
public class ClientService {
    
    public final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
}

    public void ajouterClient(Client client){
        clientRepository.save(client);  
    }
    

}
