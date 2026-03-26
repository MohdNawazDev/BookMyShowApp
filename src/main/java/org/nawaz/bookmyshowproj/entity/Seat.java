package org.nawaz.bookmyshowproj.entity;


import jakarta.persistence.*;
import lombok.*;
import org.nawaz.bookmyshowproj.enums.SeatType;

@Entity
@Table(name = "screens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seatNumber;

    @Column(name="seat_row",  nullable = false)
    private  String seatRow;

    @Column(name="seat_col",  nullable = false)
    private Integer seatCol;

    @Enumerated(EnumType.STRING) //it will compiler to use value of type string because our db does no confirmed, and all
    private SeatType seatType;

    @ManyToOne
    @JoinColumn(name = "screen_id", nullable = false)
    private Screen screen;

}
