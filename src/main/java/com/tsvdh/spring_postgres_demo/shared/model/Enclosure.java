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
@Table(name = "enclosures")
public class Enclosure {

    private @Id Integer id;

    private int capacity;
    private int food;

    public void updateWithOther(Enclosure other) {
        capacity = other.capacity;
        food = other.food;
    }

    public static Enclosure makeFrom(ResultSet resultSet) throws SQLException {
        return new Enclosure(
                resultSet.getInt("id"),
                resultSet.getInt("capacity"),
                resultSet.getInt("food")
        );
    }
}
