package common.utils.providers;

import common.utils.DataFaker;
import constants.ProductNames;
import enums.MainCategory;
import enums.SubCategory;
import enums.Title;
import models.Address;
import models.Customer;
import models.DateOfBirth;
import models.Product;

public class DataProvider {

    public static Product getProduct() {
        return Product.builder()
                .name(ProductNames.MenTshirt)
                .price(400) //change to decimal, double int?
                //.brand(Brands.POLO)
               // .availability(true) //change
                //.condition("New")
                .quantity(1)
                .category(MainCategory.MEN)
                .subCategory(SubCategory.TSHIRTS)
                .build();
    }

    public static Product getProduct2() { //TODO Change to random?
        return Product.builder()
                .name(ProductNames.MenTshirt)
                .price(400) //change to decimal, double int?
                //.brand(Brands.MADAME)
                //.availability(true) //change
                .quantity(1)
                .category(MainCategory.MEN.MEN)
                .subCategory(SubCategory.TSHIRTS.TSHIRTS)
                .build();
    }

    public static Address getAddress(){
        return Address.builder()
                .address("Address 1, costam")
                .address2("ddress 2, costam2")
                .country(Address.Country.INDIA) //random value maybe?
                .state("state")
                .city("city")
                .zipCode("1234")
                .build();
    }

    public static Address getRandomAddress(){
        return Address.builder()
                .address(DataFaker.getRandomStreet())
                .address2(DataFaker.getRandomStreet())
                .country(Address.Country.random()) //random value maybe?
                .state(DataFaker.getRandomString(8))
                .city(DataFaker.getRandomCity())
                .zipCode(DataFaker.getRandomZipCode())
                .build();
    }

    public static Customer getRandomCustomer(){
        return Customer.builder()
                .title(Title.Male)
                .name(DataFaker.getName())
                .email(DataFaker.getEmail())
                .password(DataFaker.getRandomString(5))
                .dateOfBirth(DateOfBirth
                        .builder()
                        .day(DataFaker.getNumberBetween(1,28)) //TODO handle Feb
                        .month(DataFaker.getNumberBetween(1,12))
                        .year(DataFaker.getNumberBetween(1950,2026))
                        .build())
                .newsletter(true)
                .specialOffers(false)
                .firstName(DataFaker.getName())
                .lastName(DataFaker.getLastName())
                .company(DataFaker.getRandomString(10))
                .address(getRandomAddress())
                .mobileNumber(DataFaker.getRandomPhoneNumber())
                .build();
    }

    public static Customer getCustomer(){
        return Customer.builder()
                .title(Title.Male)
                .name("Name")
                .email("777instagramail@gmail.com")
                .password("1234")
                .dateOfBirth(DateOfBirth
                        .builder()
                        .day("1") //TODO handle Feb
                        .month("10")
                        .year("1990")
                        .build())
                .newsletter(true)
                .specialOffers(false)
                .firstName(DataFaker.getName())
                .lastName(DataFaker.getLastName())
                .company("company xyz") // change to randomstring
                .address(getAddress())
                .mobileNumber("123456789")
                .build();
    }
}
