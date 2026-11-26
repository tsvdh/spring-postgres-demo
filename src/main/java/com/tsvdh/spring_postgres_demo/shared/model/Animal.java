package com.tsvdh.spring_postgres_demo.shared.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.ResultSet;
import java.sql.SQLException;

@Getter @Setter
@AllArgsConstructor
@ToString
@Table(name = "animals")
public class Animal {

    private @Id Integer id;

    private int enclosureId;
    private String type;
    private int weight;
    private int hunger;

    public Animal updateWithOther(Animal other) {
        enclosureId = other.enclosureId;
        type = other.type;
        weight = other.weight;
        hunger = other.hunger;
        return this;
    }

    public static Animal makeFrom(ResultSet resultSet) throws SQLException {
        return new Animal(
            resultSet.getInt("id"),
            resultSet.getInt("enclosure_id"),
            resultSet.getString("type"),
            resultSet.getInt("weight"),
            resultSet.getInt("hunger")
        );
    }
}
