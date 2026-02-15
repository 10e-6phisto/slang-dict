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

//@Table(name = "Languages")
@Table(name = "languages", uniqueConstraints = @UniqueConstraint(name="iso_lang_code", columnNames="code"))
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Language {

    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID id;

    // BCP-47 base language code (e.g. "en", "tr", "fr")
    @Column(nullable = false, length = 16)
    private String code;

    @Column(nullable = false, length = 128)
    private String name;
}
