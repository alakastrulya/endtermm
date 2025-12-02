package com.example.endterm.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnimalsDto {
    private Long id;
    private String name;
    private String type;
    private int age;
}
