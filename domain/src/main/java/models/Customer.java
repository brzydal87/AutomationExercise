package models;

import enums.Title;
import lombok.*;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    Title title;
    String name;
    String email;
    String password;
    DateOfBirth dateOfBirth;
    Boolean newsletter;
    Boolean specialOffers;
    String firstName;
    String lastName;
    String company;
    Address address;
    String mobileNumber;

    @Override
    public String toString() {
        return "Customer{" +
                "title=" + title +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", newsletter=" + newsletter +
                ", specialOffers=" + specialOffers +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", company='" + company + '\'' +
                ", address=" + address +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
