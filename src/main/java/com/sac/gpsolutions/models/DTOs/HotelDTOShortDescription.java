package com.sac.gpsolutions.models.DTOs;

import lombok.Data;

@Data
public class HotelDTOShortDescription {
    private Long id;

    private String name;
    private String description;
    private String address;
    private String phone;
}
