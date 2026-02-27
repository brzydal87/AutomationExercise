package models;

import enums.MainCategory;
import enums.SubCategory;
import lombok.*;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ProductShoppingCart {
        String name;
        int price; //int? double? float?
        //int quantity;
        //String brand;
        MainCategory category;
        SubCategory subCategory;
        //int totalPrice;

        @Override
        public String toString() {
                return "ProductShoppingCart{" +
                        "name='" + name + '\'' +
                        ", price=" + price +
                        ", category=" + category +
                        ", subCategory=" + subCategory +
                        '}';
        }
}
