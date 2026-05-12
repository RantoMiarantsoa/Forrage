package service;

import org.springframework.stereotype.Service;
import model.Client;
import repository.ClientRepository;
import java.util.List;

@Service
public class ClientService {

    public final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void ajouterClient(Client client) {
        clientRepository.save(client);
    }

    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    public Client getById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

}
