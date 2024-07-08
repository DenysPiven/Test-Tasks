package com.trafficlabel.dto;

import com.fasterxml.jackson.annotation.JsonCreator;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class Person {

    public final Integer id;
    public final String firstName;
    public final String lastName;
    public final Integer age;
    public final Address address;
    public final String phoneNumber;

    @JsonCreator
    public Person(@JsonProperty("id") Integer id,
                  @JsonProperty("firstName") String firstName,
                  @JsonProperty("lastName") String lastName,
                  @JsonProperty("age") Integer age,
                  @JsonProperty("address") Address address,
                  @JsonProperty("phoneNumber") String phoneNumber) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    @Builder
    public static class Address {
        public final String address1;
        public final String address2;
        public final String city;
        public final String postcode;

        @JsonCreator
        public Address(@JsonProperty("address1") String address1,
                       @JsonProperty("address2") String address2,
                       @JsonProperty("city") String city,
                       @JsonProperty("postcode") String postcode) {

            this.address1 = address1;
            this.address2 = address2;
            this.city = city;
            this.postcode = postcode;
        }
    }
}
