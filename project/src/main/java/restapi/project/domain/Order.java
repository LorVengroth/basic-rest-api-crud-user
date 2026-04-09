package restapi.project.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;


// make class to POJO (Plain Old java Object)
@Getter
@Setter
@NoArgsConstructor
// make class to be JPA entity
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue( strategy = GenerationType.UUID)
    private UUID id ;
    @Column(nullable = false)
    private Instant orderedAt ;
    @Column(nullable = false , length = 150)
    private String orderBy ;

    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines ;
}
