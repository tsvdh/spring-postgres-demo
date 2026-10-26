package com.tsvdh.spring_postgres_demo.data_jdbc.repository;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Collection;
import java.util.Optional;

public interface AnimalRepository extends CrudRepository<Animal, Integer> {

    @Query(value =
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
            rowMapperClass = AnimalsByEnclosure.class
    )
    Collection<AnimalsByEnclosure> getAnimalsByEnclosure();

    @Query(value =
            """
            SELECT e.id as enclosure_id,
               string_agg(a.type, ',') as types,
               count(*) as amount,
               sum(a.weight) as summed_weight,
               avg(a.weight) as average_weight,
               sum(a.hunger) as summed_hunger
            FROM animals a JOIN enclosures e ON a.enclosure_id = e.id
            WHERE e.id = :id
            GROUP BY e.id
            """,
            resultSetExtractorClass = AnimalsByEnclosure.class
    )
    Optional<AnimalsByEnclosure> getAnimalsByEnclosure(int id);
}
