package boldair.data;

import java.time.LocalTime;

public class AffectationView {
    
    private Long occuperId;
    private Long benevoleId;
    private Long posteId;
    private LocalTime horaire;
    private LocalTime horaire1;
    
    // Données du bénévole
    private String benevoleNom;
    private String benevolePrenom;
    private Boolean benevoleType;
    
    // Données du poste
    private String posteNom;
    private Integer posteNombrePlaces;
    private String posteHoraire;
    
    // Constructeurs
    public AffectationView() {}
    
    public AffectationView(Object[] row) {
        this.occuperId = (Long) row[0];
        this.benevoleId = (Long) row[1];
        this.posteId = (Long) row[2];
        this.horaire = (LocalTime) row[3];
        this.horaire1 = (LocalTime) row[4];
        this.benevoleNom = (String) row[5];
        this.benevolePrenom = (String) row[6];
        this.benevoleType = (Boolean) row[7];
        this.posteNom = (String) row[8];
        this.posteNombrePlaces = (Integer) row[9];
       // this.posteHoraire = (String) row[9];
       
    }
    
    // Getters et Setters
    public Long getOccuperId() { return occuperId; }
    public void setOccuperId(Long occuperId) { this.occuperId = occuperId; }
    
    public Long getBenevoleId() { return benevoleId; }
    public void setBenevoleId(Long benevoleId) { this.benevoleId = benevoleId; }
    
    public Long getPosteId() { return posteId; }
    public void setPosteId(Long posteId) { this.posteId = posteId; }
    
    public LocalTime getHoraire() { return horaire; }
    public void setHoraire(LocalTime horaire) { this.horaire = horaire; }
    public LocalTime getHoraire1() { return horaire1; }
    public void setHoraire1(LocalTime horaire1) { this.horaire1 = horaire1; }
    
    public String getBenevoleNom() { return benevoleNom; }
    public void setBenevoleNom(String benevoleNom) { this.benevoleNom = benevoleNom; }
    
    public String getBenevolePrenom() { return benevolePrenom; }
    public void setBenevolePrenom(String benevolePrenom) { this.benevolePrenom = benevolePrenom; }
    
    public Boolean getBenevoleType() { return benevoleType; }
    public void setBenevoleType(Boolean benevoleType) { this.benevoleType = benevoleType; }
    
    public String getPosteNom() { return posteNom; }
    public void setPosteNom(String posteNom) { this.posteNom = posteNom; }
    
    public Integer getPosteNombrePlaces() { return posteNombrePlaces; }
    public void setPosteNombrePlaces(Integer posteNombrePlaces) { this.posteNombrePlaces = posteNombrePlaces; }
    
    public String getPosteHoraire() { return posteHoraire; }
    public void setPosteHoraire(String posteHoraire) { this.posteHoraire = posteHoraire; }
    
    // Méthodes utilitaires
    public String getBenevoleTypeText() {
        return benevoleType != null && benevoleType ? "Permanent" : "Temporaire";
    }
    
    public int getPlacesRestantes() {
        // Cette méthode sera utilisée côté contrôleur pour calculer les places restantes
        return posteNombrePlaces != null ? posteNombrePlaces : 0;
    }
}