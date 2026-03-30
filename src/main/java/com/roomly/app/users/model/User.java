package com.roomly.app.users.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "lifestyleTags")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    @JsonIgnore
    private String password;

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();

    private String city;

    private Integer age;

    private Double salary;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Boolean verified = false;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> lifestyleTags;


}
