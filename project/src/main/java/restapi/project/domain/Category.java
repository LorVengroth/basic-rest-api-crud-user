package restapi.project.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
// make class to be JPA entity
@Entity
@Table(name = "categories")
public class Category {
    @Id
    private String id ;
    @Column( length = 50 , unique = true , nullable = false )
    private String name ;

    @OneToMany( mappedBy = "category")
    private List<Product> products;
}
