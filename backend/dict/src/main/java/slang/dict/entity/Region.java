package slang.dict.entity;


import jakarta.persistence.*;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

/**
 *
 * @author Umut Makascıoğlu
 */

//@Table(name = "Languages")
@Table(name = "regions", uniqueConstraints = @UniqueConstraint(name="iso_region_lang_code", columnNames={"language_id","code"}))
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Region {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Language language;

    // e.g. "TR", "US", "GB", "MX" (or "tr-TR" style if you prefer)
    @Column(nullable = false, length = 16)
    private String code;

    @Column(nullable = false, length = 128)
    private String name;

}