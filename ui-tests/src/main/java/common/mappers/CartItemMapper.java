package common.mappers;

import models.Product;
import models.ProductShoppingCart;

public class CartItemMapper {

    private CartItemMapper() {}

    public static ProductShoppingCart fromProduct(Product product) {
        return ProductShoppingCart.builder()
                .name(product.getName())
                .price(product.getPrice())
                //.quantity(quantity)
                //.brand(product.getBrand())
                .category(product.getCategory())
                .subCategory(product.getSubCategory())
                .build();
    }
}
