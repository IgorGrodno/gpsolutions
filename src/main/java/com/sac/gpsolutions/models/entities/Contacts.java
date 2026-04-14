package com.sac.gpsolutions.models.entities;

import jakarta.persistence.*;
import lombok.Data;

@Embeddable
@Data
public class Contacts {
    private String phone;
    private String email;
}
