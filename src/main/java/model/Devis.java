package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.CascadeType;
/**
 * @author ranto
 */
@Entity
@Table(name="devis")
public class Devis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_devis")
    private Long idDevis;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_demande", nullable = false)
    private Demande demande;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

     @OneToMany(mappedBy = "devis", cascade = CascadeType.ALL, orphanRemoval = true)
     private List<DetailDevis> detailDevis;
        @ManyToOne
    @JoinColumn(name = "id_type")
    private TypeDevis typeDevis;


    public Devis(){

    }
    public Devis(Long idDevis, Demande demande, LocalDateTime dateCreation,TypeDevis typeDevis) {
        this.idDevis = idDevis;
        this.demande = demande;
        this.dateCreation = dateCreation;
        this.typeDevis = typeDevis;
    }
    public void setIdDevis(Long idDevis) {
        this.idDevis = idDevis;
    }
    public void setDemande(Demande demande) {
        this.demande = demande;
    }
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    public Long getIdDevis() {
        return idDevis;
    }
    public Demande getDemande() {
        return demande;
    }
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    
    public TypeDevis getTypeDevis() {
            return typeDevis;
        }
        public void setTypeDevis(TypeDevis typeDevis) {
            this.typeDevis = typeDevis;
        }

}
