package com.hotel.HotelService.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "microservices_hotels",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "NAME")
        }
)
public class Hotel {

    @Id
    @Column(name = "ID")
    private String id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "LOCATION")
    private String location;

    @Column(name = "ABOUT")
    private String about;

    // ❌ Code Smell: Unused field
    private static int count = 0;

    // ❌ Bug Example: Poorly written equals (violates contract)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return false; // ❌ Ignoring type & field comparisons
    }

    // ❌ Security Issue: Sensitive info exposure (pretend)
    public String getDebugInfo() {
        return "Hotel ID=" + id + ", Name=" + name;
    }

	
}
