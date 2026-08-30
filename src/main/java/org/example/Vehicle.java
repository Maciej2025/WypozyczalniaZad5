package org.example;
import lombok.*;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Vehicle{
    private String id;
    private String category;
    private String brand;
    private String model;
    private int year;
    private String plate;
    private double price;
    private Map<String, Object> attributes;


    public String toString(){
        return "id: " + id + ", brand: " +  brand +  ", model: " +  model +  ", year: " +  year +  ", price: " +  price;
    }
}