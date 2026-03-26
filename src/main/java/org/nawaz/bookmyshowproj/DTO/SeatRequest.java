package org.nawaz.bookmyshowproj.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.nawaz.bookmyshowproj.enums.SeatType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SeatRequest {

    private String SeatNumber;
    private String row;
    private String col;
    private SeatType seatType;
    private Long screenId;
}
