package org.nawaz.bookmyshowproj.entity;

import jakarta.persistence.*;
import lombok.*;
import org.nawaz.bookmyshowproj.enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Bookings")
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Boorking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;


    @ManyToOne
    @JoinTable(
            //relationship between booking table and seat
            name = "booking_seat",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "seat_id")
    )
    private List<Seat> seat;

    private Double totalPrice;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;

    private LocalDateTime bookedAt;

    @PrePersist
    private void onCreate()
    {
        this.bookedAt = LocalDateTime.now(); //me chahta ho jab bhi primary key record banega na iski value store ho jaye
        if(this.bookingStatus == null)
        {
            this.bookingStatus = BookingStatus.CONFIRMED;
        }
    }
}
