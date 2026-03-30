package com.roomly.app.users.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data

@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String city;
    private Integer age;
    private Boolean verified;
    private List<String> lifestyleTags;
}