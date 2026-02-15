package slang.dict.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;
/**
 *
 * @author Umut Makascıoğlu
 */

@Table(name = "countries", uniqueConstraints = @UniqueConstraint(name="iso_lang_code", columnNames="code"))
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Country {

    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID id;

    @Column(nullable=false, length=2)
    private String code; // "TR"

    @Column(nullable=false, length=128)
    private String name;

    // optional: centroid lat/lon for label placement
    private Double centroidLat;
    private Double centroidLon;
}
