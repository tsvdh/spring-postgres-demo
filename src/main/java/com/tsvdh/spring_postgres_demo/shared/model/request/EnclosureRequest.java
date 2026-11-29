package com.tsvdh.spring_postgres_demo.shared.model.request;

import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class EnclosureRequest {

    private final int capacity;
    private final int food;

    public Enclosure toEnclosure() {
        return new Enclosure(null, capacity, food);
    }
}
