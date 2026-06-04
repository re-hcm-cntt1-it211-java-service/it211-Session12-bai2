package com.example.bai2.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    private Long id;
    private String courseName;
    private String instructor;
    private Integer durationHours;
    private Double fee;
}
