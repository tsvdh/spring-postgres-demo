package com.tsvdh.spring_postgres_demo.jdbc.service;

import com.tsvdh.spring_postgres_demo.jdbc.repository.ZooRepository;
import com.tsvdh.spring_postgres_demo.shared.model.request.AnimalRequest;
import com.tsvdh.spring_postgres_demo.shared.model.request.EnclosureRequest;
import com.tsvdh.spring_postgres_demo.web.exceptions.IdDoesNotExistException;
import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import com.tsvdh.spring_postgres_demo.shared.service.ZooService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ZooServiceJDBC implements ZooService {

    private final ZooRepository zooRepository;

    public Animal getAnimal(int id) {
        return zooRepository.getAnimal(id).orElseThrow(() -> new IdDoesNotExistException(id));
    }

    public Collection<Animal> getAnimals() {
        return zooRepository.getAnimals();
    }

    public int addAnimal(AnimalRequest animalRequest) {
        return zooRepository.addAnimal(animalRequest);
    }

    public void updateAnimal(Animal newAnimal) {
        Optional<Animal> optAnimal = zooRepository.getAnimal(newAnimal.getId());
        if (optAnimal.isEmpty())
            throw new IdDoesNotExistException(newAnimal.getId());

        var animal = optAnimal.get();
        animal.updateWithOther(newAnimal);
        zooRepository.updateAnimal(animal);
    }

    public void deleteAnimal(int id) {
        if (zooRepository.getAnimal(id).isEmpty())
            throw new IdDoesNotExistException(id);

        zooRepository.deleteAnimal(id);
    }

    public Enclosure getEnclosure(int id) {
        return zooRepository.getEnclosure(id).orElseThrow();
    }

    public Collection<Enclosure> getEnclosures() {
        return zooRepository.getEnclosures();
    }

    public int addEnclosure(EnclosureRequest enclosureRequest) {
        return zooRepository.addEnclosure(enclosureRequest);
    }

    public void updateEnclosure(Enclosure newEnclosure) {
        var optEnclosure = zooRepository.getEnclosure(newEnclosure.getId());
        if (optEnclosure.isEmpty())
            throw new IdDoesNotExistException(newEnclosure.getId());

        var enclosure = optEnclosure.get();
        enclosure.updateWithOther(newEnclosure);
        zooRepository.updateEnclosure(enclosure);
    }

    public void deleteEnclosure(int id) {
        if (zooRepository.getEnclosure(id).isEmpty())
            throw new IdDoesNotExistException(id);

        zooRepository.deleteEnclosure(id);
    }

    public AnimalsByEnclosure getAnimalsByEnclosure(int id) {
        return zooRepository.getAnimalsByEnclosure(id).orElseThrow();
    }

    public Collection<AnimalsByEnclosure> getAnimalsByEnclosure() {
        return zooRepository.getAnimalsByEnclosure();
    }
}
