package com.roomly.app.users.dto;


import lombok.Data;

import java.util.List;

@Data
public class UpdateUserRequest {

    private String name;
    private String city;
    private Integer age;
    private String description;
    private Double salary;

    private List<String> lifestyleTags;
}
