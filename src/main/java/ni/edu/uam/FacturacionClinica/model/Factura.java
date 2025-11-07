package ni.edu.uam.FacturacionClinica.model;

import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.DescriptionsList;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Factura extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="pacienteId",referencedColumnName = "id")
    @DescriptionsList(
            descriptionProperties = "primerNombre,segundoNombre" +
                    ",primerApellido,segundoApellido"
    )
    private Paciente paciente;
    private LocalDate fechaFactura;
    private Double monto;
}
