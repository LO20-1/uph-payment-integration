package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * System Parameter ePayment entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "System_Parameter_ePayment")
public class SystemParameterEPayment {

    @Id
    @Column(name = "Parameter_Name", length = 50)
    private String parameterName;

    @Column(name = "Parameter_Value", length = 50)
    private String parameterValue;

    @Column(name = "Parameter_Description", columnDefinition = "TEXT")
    private String parameterDescription;
}
