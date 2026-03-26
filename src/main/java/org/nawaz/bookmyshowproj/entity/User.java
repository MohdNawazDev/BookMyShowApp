package org.nawaz.bookmyshowproj.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder //agar tumhe object banan hai kisi ka bhi name hai to name ka bana do email hai email ka banado there is
//no need to make parameter constructor and initialize all the fields. iska object ka simplyfy karna
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;


    private String email;
    private String password;
    private String phone;
    private LocalDateTime createdAt;

    @PrePersist //
    protected void onCreate()
    {
        this.createdAt = LocalDateTime.now();
    }
}
