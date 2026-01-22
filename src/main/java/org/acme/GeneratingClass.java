package org.acme;


import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import org.acme.entity.Person;

@Dependent
public class GeneratingClass {

    private Person person;
    @Inject
    public GeneratingClass(Person person)
    {
        generatePerson(person);
    }

    public Person generatePerson(Person person)
    {
        person = Person.builder()
                .amount(20000000.00)
                .cost(12.00)
                .fullName("Musa Daniel")
                .personAddress("Nigeria Benue Agatu")
                .state("Benue")
                .country("Nigeria")
                .street("Agatu")
                .build();
        return person;
    }
    public Person getPerson()
    {
        return generatePerson(person);
    }


}
