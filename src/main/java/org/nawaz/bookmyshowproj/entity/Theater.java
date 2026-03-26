package org.nawaz.bookmyshowproj.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Theater")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String address;

    //theater and city aapas me connect hone chahiye
    //many theater to one city mapping
    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private City city;


}
