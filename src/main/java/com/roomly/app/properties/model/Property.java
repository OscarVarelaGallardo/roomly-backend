package com.roomly.app.properties.model;

import com.roomly.app.users.model.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "properties")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String city;

    private Double price;

    // 🔗 Relación con usuario (dueño)
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}