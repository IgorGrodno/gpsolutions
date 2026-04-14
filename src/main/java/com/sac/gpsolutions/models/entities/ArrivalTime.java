package com.sac.gpsolutions.models.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;

@Embeddable
@Data
public class ArrivalTime {
    private LocalTime  checkIn;
    private LocalTime checkOut;


}
