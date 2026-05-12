
package controller;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.transaction.annotation.Transactional;
import model.Commune;
import model.Demande;
import service.ClientService;
import service.DemandeService;
import java.util.List;
import model.Client;
import service.CommuneService;

@RequestMapping("/demandes")
@Controller
public class DemandeController {

    private final DemandeService demandeService;
    private final ClientService clientService;
    private final CommuneService communeService;

    public DemandeController(DemandeService demandeService, ClientService clientService,
            CommuneService communeService) {
        this.demandeService = demandeService;
        this.clientService = clientService;
        this.communeService = communeService;
    }

    @GetMapping("/list")
    @Transactional
    public ModelAndView list() {
        ModelAndView mav = new ModelAndView("demandes/list");
        List<Demande> demandes = demandeService.getAll();
        List<Client> clients = clientService.getAll();
        List<Commune> communes = communeService.getAll();

        mav.addObject("demandes", demandes);
        mav.addObject("clients", clients);
        mav.addObject("communes", communes);

        return mav;
    }

    @GetMapping("/create")
    public ModelAndView showCreateForm() {
        ModelAndView mav = new ModelAndView("demandes/form");
        List<Commune> communes = communeService.getAll();
        mav.addObject("communes", communes);
        return mav;
    }

    @PostMapping("/create")
    @Transactional
    public String insererDemande(Demande demande, @RequestParam String nomClient, @RequestParam String adresse,
            @RequestParam Long communeId) {

        Client client = new Client();
        client.setNomClient(nomClient);
        client.setAdresse(adresse);
        clientService.ajouterClient(client);

        Commune commune = communeService.getById(communeId);

        demande.setClient(client);
        demande.setCommune(commune);

        demandeService.inserer(demande);

        return "redirect:/demandes/list";
    }

}
