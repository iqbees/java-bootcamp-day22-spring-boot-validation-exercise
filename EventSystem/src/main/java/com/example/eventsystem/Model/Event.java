package com.example.eventsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {

    @NotEmpty(message = "ID should be not empty")
    @Size(min = 3, message = "ID size should be 3 or more")
    private String id;

    @NotEmpty(message = "Description should be not empty")
    @Size(min = 16, message = "Description size should be 16 or more")
    private String description;

    @NotNull(message = "Capacity should be not null")
    @Min(value = 25, message = "Capacity should be 25 or more")
    private Integer capacity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Start date should be not null")
    @Future(message = "The start date should be in the future")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "End date should be not null")
    @Future(message = "The end date should be in the future")
    private LocalDate endDate;
}