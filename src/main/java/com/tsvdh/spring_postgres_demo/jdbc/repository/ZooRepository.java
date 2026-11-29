package com.tsvdh.spring_postgres_demo.jdbc.repository;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import com.tsvdh.spring_postgres_demo.shared.model.request.AnimalRequest;
import com.tsvdh.spring_postgres_demo.shared.model.request.EnclosureRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ZooRepository {

    private final JdbcTemplate jdbcTemplate;

    public Optional<Animal> getAnimal(int id) {
        return jdbcTemplate.query(
                """
                SELECT * FROM animals
                WHERE id = ?
                """,
                rs -> rs.next() ? Optional.of(Animal.makeFrom(rs)) : Optional.empty(),
                id
        );
    }

    public Collection<Animal> getAnimals() {
        return jdbcTemplate.query(
                """
                SELECT * FROM animals
                """,
                (rs, _) -> Animal.makeFrom(rs)
        );
    }

    public int addAnimal(AnimalRequest animalRequest) {
        return jdbcTemplate.query(
                """
                INSERT INTO animals VALUES (default, ?, ?, ?, ?)
                RETURNING id;
                """,
                rs -> {
                    rs.next();
                    return rs.getInt("id");
                },
                animalRequest.getEnclosureId(), animalRequest.getType(), animalRequest.getWeight(), animalRequest.getHunger()
        );
    }

    public void updateAnimal(Animal animal) {
        jdbcTemplate.update(
                """
                UPDATE animals
                SET type = ?, weight = ?, enclosure_id = ?, hunger = ?
                WHERE id = ?
                """,
                animal.getEnclosureId(), animal.getType(), animal.getWeight(), animal.getHunger(), animal.getId()
        );
    }

    public void deleteAnimal(int id) {
        jdbcTemplate.update(
                """
                DELETE FROM animals
                WHERE id = ?
                """,
                id
        );
    }

    public Optional<Enclosure> getEnclosure(int id) {
        return jdbcTemplate.query(
                """
                SELECT * FROM enclosures
                WHERE id = ?
                """,
                rs -> rs.next() ? Optional.of(Enclosure.makeFrom(rs)) : Optional.empty(),
                id
        );
    }

    public Collection<Enclosure> getEnclosures() {
        return jdbcTemplate.query(
                """
                SELECT * FROM enclosures
                """,
                (rs, _) -> Enclosure.makeFrom(rs)
        );
    }

    public int addEnclosure(EnclosureRequest enclosureRequest) {
        return jdbcTemplate.query(
                """
                INSERT INTO enclosures VALUES (default, ?, ?)
                RETURNING id;
                """,
                rs -> {
                    rs.next();
                    return rs.getInt("id");
                },
                enclosureRequest.getCapacity(), enclosureRequest.getFood()
        );
    }

    public void updateEnclosure(Enclosure enclosure) {
        jdbcTemplate.update(
                """
                UPDATE enclosures
                SET capacity = ?, food = ?
                WHERE id = ?
                """,
                enclosure.getCapacity(), enclosure.getFood(), enclosure.getId()
        );
    }

    public void deleteEnclosure(int id) {
        jdbcTemplate.update(
                """
                DELETE FROM enclosures
                WHERE id = ?
                """,
                id
        );
    }

    public Optional<AnimalsByEnclosure> getAnimalsByEnclosure(int id) {
        return jdbcTemplate.query(
                """
                SELECT e.id as enclosure_id,
                   string_agg(a.type, ',') as types,
                   count(*) as amount,
                   sum(a.weight) as summed_weight,
                   avg(a.weight) as average_weight,
                   sum(a.hunger) as summed_hunger
                FROM animals a JOIN enclosures e ON a.enclosure_id = e.id
                WHERE e.id = ?
                GROUP BY e.id
                """,
                (rs) -> rs.next() ? Optional.of(AnimalsByEnclosure.makeFrom(rs)) : Optional.empty(),
                id
        );
    }

    public Collection<AnimalsByEnclosure> getAnimalsByEnclosure() {
        return jdbcTemplate.query(
                """
                SELECT e.id as enclosure_id,
                    string_agg(a.type, ',') as types,
                    count(*) as amount,
                    sum(a.weight) as summed_weight,
                    avg(a.weight) as average_weight,
                    sum(a.hunger) as summed_hunger
                FROM animals a JOIN enclosures e ON a.enclosure_id = e.id
                GROUP BY e.id
                """,
                (rs, _) -> AnimalsByEnclosure.makeFrom(rs)
        );
    }
}
