package org.acme;

import jakarta.enterprise.context.Dependent;
import lombok.*;

@Dependent
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Person {

    private String fullName;
    private String personAddress;
    private double amount;
    private double cost;

}
