package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.transaction.annotation.Transactional;
import service.*;
import jakarta.annotation.Generated;
import model.Commune;
import model.Demande;
import model.Devis;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import java.util.List;
@RequestMapping("/devis")
@Controller
public class DevisController {
    private final DemandeService demandeService;
    private final DevisService devisService;
    public DevisController(DemandeService demandeService, DevisService devisService) {
        this.demandeService = demandeService;
        this.devisService = devisService;
    }
    


 @GetMapping("/save")
 public ModelAndView showDevisForm(){
    ModelAndView mav = new ModelAndView("devis/form");
    List<Demande> demande = demandeService.getAll();
    mav.addObject("demande",demande);
    return mav;
 }
 
@PostMapping("/save")
@Transactional
public ModelAndView saveDevis(@RequestParam("idDemande") int idDemande) {

    Demande demande = demandeService.getById(idDemande);

    Devis devis = new Devis();
    devis.setDemande(demande);
    devis.setDateCreation(LocalDateTime.now());

    devisService.insererDevis(devis);

    ModelAndView mav = new ModelAndView();
    mav.setViewName("redirect:/devis/list");

    return mav;
}
@GetMapping("/list")
@Transactional
public ModelAndView list() {

    ModelAndView mav = new ModelAndView("devis/list");
List<Devis> lstd =  devisService.getAll();
mav.addObject("devis",lstd);
    return mav;

}
}
