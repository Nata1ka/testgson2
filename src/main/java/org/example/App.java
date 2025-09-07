package org.example; /* JSON / XML */

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.Arrays;

class Address {
    String country;
    String city;

    @Override
    public String toString() {
        return "Address{" + "country='" + country + '\'' + ", city='" + city + '\'' + '}';
    }
}

class Person {
    String name;
    String surname;
    int age;
    String[] phones;
    Address address;

    @Override
    public String toString() {
        return "Person{" + "name='" + name + '\'' + ", surname='" + surname + '\'' + ", age=" + age + ", phones=" + Arrays.toString(phones) + ", address=" + address + '}';
    }
}

public class App {
    static final String JSON = """
            {
             "name": "Vsevolod",
             "surname": "SN",
             "phones": ["380542658877", "380526987744"],
             "age": 38,
             "address": { "country": "UA", "city": "Odesa" }
             }
            """;

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Person person = gson.fromJson(JSON, Person.class);
        System.out.println(person);
    }
}