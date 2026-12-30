package outercode.com.jpa.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    private LocalDateTime orderDate;
    private LocalDateTime conclusionDate;
    private Integer invoiceId;
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    @Embedded
    private AddressDeliveryRequest addressDelivery;
}
