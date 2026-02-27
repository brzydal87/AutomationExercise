package clients;

import io.restassured.response.Response;
import models.Customer;
import org.assertj.core.api.Assertions;

import static io.restassured.RestAssured.given;

public class CustomerClient {

    public void delete(Customer customer) {
        Response response = given()
                .baseUri("https://automationexercise.com")  //TODO move to const
                .formParam("email",    customer.getEmail())
                .formParam("password", customer.getPassword())
                .when()
                .delete(ApiConst.DELETE.apiConst)
                .then()
                .statusCode(200)
                .extract()
                .response();

        String message = response.jsonPath().getString("message");

        Assertions.assertThat(message)
                .as("Wiadomość po usunięciu konta")
                .isEqualTo("Account deleted!");
    }

    public void create(Customer customer) {
        Response response = given()
                .baseUri("https://automationexercise.com") //TODO move to const
                .formParam("email",    customer.getEmail())
                .formParam("password", customer.getPassword())
                .formParam("name", customer.getName())
                .formParam("title", customer.getTitle())
                .formParam("birth_day", customer.getDateOfBirth().getDay())
                .formParam("birth_month", customer.getDateOfBirth().getMonth())
                .formParam("birth_year", customer.getDateOfBirth().getYear())
                .formParam("firstname", customer.getFirstName())
                .formParam("lastname", customer.getLastName())
                .formParam("company", customer.getCompany())
                .formParam("address1", customer.getAddress().getAddress())
                .formParam("address2", customer.getAddress().getAddress2())
                .formParam("country", customer.getAddress().getCountry())
                .formParam("zipcode", customer.getAddress().getZipCode())
                .formParam("state", customer.getAddress().getState())
                .formParam("city", customer.getAddress().getCity())
                .formParam("mobile_number", customer.getMobileNumber())
                .when()
                .post(ApiConst.POST.apiConst)
                .then()
                .statusCode(200)
                .extract()
                .response();

        String message = response.jsonPath().getString("message");

        Assertions.assertThat(message)
                .as("Wiadomość po dodaniu konta")
                .isEqualTo("User created!");
    }
}
