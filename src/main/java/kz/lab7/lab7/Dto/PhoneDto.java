package kz.lab7.lab7.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PhoneDto {

    private Long id;
    private String brand;
    private String model;
    private int year;
    private int price;

}
