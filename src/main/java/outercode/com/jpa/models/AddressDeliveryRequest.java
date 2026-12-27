package outercode.com.jpa.models;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class AddressDeliveryRequest {
    private String cep;
    private String publicPlace;
    private String number;
    private String neighborhood;
    private String city;
    private String state;
    private String complement;
}
