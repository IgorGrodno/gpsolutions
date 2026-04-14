package com.sac.gpsolutions.models.DTOs;

import com.sac.gpsolutions.models.entities.Address;
import com.sac.gpsolutions.models.entities.ArrivalTime;
import com.sac.gpsolutions.models.entities.Contacts;
import lombok.Data;

@Data
public class HotelCreateDTO {
    private String name;
    private String description;
    private String brand;
    private Address address;
    private Contacts contacts;
    private ArrivalTime arrivalTime;
}
