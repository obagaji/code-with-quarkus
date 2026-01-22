package org.acme.service;

import org.acme.entity.Person;

import java.util.function.Supplier;

public class NoSuchUser extends RuntimeException implements Supplier<Person> {
    @Override
    public Person get() {
        return Person.builder()
                .id(0)
                .personAddress(" No address")
                .state("no value")
                .cost(00.0)
                .street("no value")
                .country("no value")
                .fullName("no value")
                .amount(0.0)
                .build();
    }
}
