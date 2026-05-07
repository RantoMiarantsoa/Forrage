
package controller;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.transaction.annotation.Transactional;

import model.Demande;
import service.ClientService;
import service.DemandeService;
import java.util.List;
import model.Client;

@RequestMapping("/demandes")
@Controller
public class DemandeController {

    private final DemandeService demandeService;
    private final ClientService clientService;
    public DemandeController(DemandeService demandeService,ClientService clientService) {
        this.demandeService = demandeService;
        this.clientService = clientService;
    }

    @GetMapping
    public ModelAndView listDemande() {
        ModelAndView mav = new ModelAndView("demandes/list");
        List<Demande> demandes = demandeService.getAll();
        mav.addObject("demandes", demandes);
        return mav;
    }

    @GetMapping("/list")
    public ModelAndView list() {
        ModelAndView mav = new ModelAndView("demandes/list");
        List<Demande> demandes = demandeService.getAll();
        mav.addObject("demandes", demandes);
        return mav;
    }

    @GetMapping("/create")
    public ModelAndView showCreateForm() {
        return new ModelAndView("demandes/form");
    }

    @PostMapping("/create")
    @Transactional
    public String insererDemande(Demande demande,Client client) {
        demandeService.inserer(demande);
        clientService.ajouterClient(client);
        return "redirect:/demandes/list";
    }
}
