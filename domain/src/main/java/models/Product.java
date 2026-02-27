package models;

import enums.Brands;
import lombok.*;
import enums.MainCategory;
import enums.SubCategory;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Product {
    String name;
    int price; //or double?
    int quantity;
    Boolean availability;
    Brands brand;
    MainCategory category;
    SubCategory subCategory;

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", availability=" + availability +
                ", brand=" + brand +
                ", category=" + category +
                ", subCategory=" + subCategory +
                '}';
    }
}
