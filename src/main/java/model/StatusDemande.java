package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.time.LocalDateTime;

@Entity
@Table(name = "status_demande")
public class StatusDemande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_demande", nullable = false)
    private Demande demande;

  
@Column(name = "id_status", nullable = false)
 private int idStatus;

  
    @Column(name = "date_status")
    private LocalDateTime dateStatus;

    public StatusDemande() {
    }

    public StatusDemande(int id, Demande demande, int statut, LocalDateTime dateStatus) {
        this.id = id;
        this.demande = demande;
        this.idStatus = statut;
        this.dateStatus = dateStatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Demande getDemande() {
        return demande;
    }

    public void setDemande(Demande demande) {
        this.demande = demande;
    }

     public int getIdStatus() {
    return idStatus;
}

public void setIdStatus(int idStatus) {
    this.idStatus = idStatus;
}

    public LocalDateTime getDateStatus() {
        return dateStatus;
    }

    public void setDateStatus(LocalDateTime dateStatus) {
        this.dateStatus = dateStatus;
    }
}
