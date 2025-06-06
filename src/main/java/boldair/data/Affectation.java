package boldair.data;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Transient;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("ocuuper")
public class Affectation {
    @Id
    @Column("occuper_id")
    private Long id;

    @Column("id")
    private Long idBenevole;

    @Column("id_1")
    private Long idPoste;

    @Column("horaire")
    private java.time.LocalTime horaire;
    
    @Column("horaire1")
    private java.time.LocalTime horaire1;

    @Transient
    private Benevole benevole;

    @Transient
    private Poste poste;
}