package com.tsvdh.spring_postgres_demo.shared.model.request;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AnimalRequest {

    private final int enclosureId;
    private final String type;
    private final int weight;
    private final int hunger;

    public Animal toAnimal() {
        return new Animal(null, enclosureId, type, weight, hunger);
    }
}
