package com.tsvdh.spring_postgres_demo.shared.service;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;

import java.util.Collection;

public interface ZooService {

    Animal getAnimal(int id);

    Collection<Animal> getAnimals();

    Integer addAnimal(Animal animal);

    void updateAnimal(Animal newAnimal);

    void deleteAnimal(int id);

    Enclosure getEnclosure(int id);

    Collection<Enclosure> getEnclosures();

    Integer addEnclosure(Enclosure enclosure);

    void updateEnclosure(Enclosure newEnclosure);

    void deleteEnclosure(int id);

    AnimalsByEnclosure getAnimalsByEnclosure(int id);

    Collection<AnimalsByEnclosure> getAnimalsByEnclosure();
}
