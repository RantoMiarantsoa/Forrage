package model;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;
@Entity
@Table(name="detail_devis")
public class DetailDevis {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name="id_detail")
   private int idDetail;

      @ManyToOne(fetch = FetchType.EAGER, optional = false)
     @JoinColumn(name = "id_devis", nullable = false)
     private Devis devis;

    @Column(name="designation")
    private String designatiobn;

    @Column(name="quantite")
    private double quantite;

    @Column(name="pu")
    private double pu;

    public DetailDevis(int idDetail, Devis devis, String designatiobn, double quantite, double pu) {
        this.idDetail = idDetail;
        this.devis = devis;
        this.designatiobn = designatiobn;
        this.quantite = quantite;
        this.pu = pu;
    }

    public DetailDevis() {
    }

    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public Devis getDevis() {
        return devis;
    }

    public void setDevis(Devis devis) {
        this.devis = devis;
    }

    public String getDesignatiobn() {
        return designatiobn;
    }

    public void setDesignatiobn(String designatiobn) {
        this.designatiobn = designatiobn;
    }

    public double getQuantite() {
        return quantite;
    }

    public void setQuantite(double quantite) {
        this.quantite = quantite;
    }

    public double getPu() {
        return pu;
    }

    public void setPu(double pu) {
        this.pu = pu;
    }

    

}