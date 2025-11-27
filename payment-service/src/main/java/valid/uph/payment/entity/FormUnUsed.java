package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Form UnUsed entity class.
 */
@Getter
@Setter
@Entity
@Builder
@Table(name = "Form_UnUsed")
public class FormUnUsed {

    @Id
    @Column(name = "noform_unused")
    private Long noformUnused;
}
