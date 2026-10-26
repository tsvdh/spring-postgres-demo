package com.tsvdh.spring_postgres_demo.shared.model.projection;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AnimalsByEnclosure implements
        RowMapper<AnimalsByEnclosure>,
        ResultSetExtractor<Optional<AnimalsByEnclosure>>
{

    private int enclosureId;
    private Set<String> types;
    private int amount;
    private int summedWeight;
    private float averageWeight;
    private int summedHunger;

    public static AnimalsByEnclosure makeFrom(ResultSet resultSet) throws SQLException {
        return new AnimalsByEnclosure(
            resultSet.getInt("enclosure_id"),
            Arrays.stream(resultSet.getString("types")
                                   .split(",")).collect(Collectors.toSet()),
            resultSet.getInt("amount"),
            resultSet.getInt("summed_weight"),
            resultSet.getFloat("average_weight"),
            resultSet.getInt("summed_hunger")
        );
    }

    @Override
    public AnimalsByEnclosure mapRow(@NonNull ResultSet rs, int rowNum) throws SQLException {
        return makeFrom(rs);
    }

    @Override
    public Optional<AnimalsByEnclosure> extractData(@NonNull ResultSet rs) throws SQLException {
        return rs.next() ? Optional.of(AnimalsByEnclosure.makeFrom(rs)) : Optional.empty();
    }
}
