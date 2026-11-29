package com.tsvdh.spring_postgres_demo.data_jdbc.service;

import com.tsvdh.spring_postgres_demo.data_jdbc.repository.AnimalRepository;
import com.tsvdh.spring_postgres_demo.data_jdbc.repository.EnclosureRepository;
import com.tsvdh.spring_postgres_demo.shared.model.request.AnimalRequest;
import com.tsvdh.spring_postgres_demo.shared.model.request.EnclosureRequest;
import com.tsvdh.spring_postgres_demo.web.exceptions.IdDoesNotExistException;
import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import com.tsvdh.spring_postgres_demo.shared.service.ZooService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class ZooServiceDataJDBC implements ZooService {

    private final AnimalRepository animalRepository;
    private final EnclosureRepository enclosureRepository;

    @Override
    public Animal getAnimal(int id) {
        return animalRepository.findById(id).orElseThrow(() -> new IdDoesNotExistException(id));
    }

    @Override
    public Collection<Animal> getAnimals() {
        var animals = new ArrayList<Animal>();
        animalRepository.findAll().forEach(animals::add);
        return animals;
    }

    @Override
    public int addAnimal(AnimalRequest animalRequest) {
        return animalRepository.save(animalRequest.toAnimal()).getId();
    }

    @Override
    public void updateAnimal(Animal newAnimal) {
        var optAnimal = animalRepository.findById(newAnimal.getId());
        if (optAnimal.isEmpty())
            throw new IdDoesNotExistException(newAnimal.getId());

        var animal = optAnimal.get();
        animal.updateWithOther(newAnimal);
        animalRepository.save(animal);
    }

    @Override
    public void deleteAnimal(int id) {
        if (animalRepository.findById(id).isEmpty())
            throw new IdDoesNotExistException(id);

        animalRepository.deleteById(id);
    }

    @Override
    public Enclosure getEnclosure(int id) {
        return enclosureRepository.findById(id).orElseThrow();
    }

    @Override
    public Collection<Enclosure> getEnclosures() {
        var enclosures = new ArrayList<Enclosure>();
        enclosureRepository.findAll().forEach(enclosures::add);
        return enclosures;
    }

    @Override
    public int addEnclosure(EnclosureRequest enclosureRequest) {
        return enclosureRepository.save(enclosureRequest.toEnclosure()).getId();
    }

    @Override
    public void updateEnclosure(Enclosure newEnclosure) {
        var optEnclosure = enclosureRepository.findById(newEnclosure.getId());
        if (optEnclosure.isEmpty())
            throw new IdDoesNotExistException(newEnclosure.getId());

        var enclosure = optEnclosure.get();
        enclosure.updateWithOther(newEnclosure);
        enclosureRepository.save(enclosure);
    }

    @Override
    public void deleteEnclosure(int id) {
        if (enclosureRepository.findById(id).isEmpty())
            throw new IdDoesNotExistException(id);

        enclosureRepository.deleteById(id);
    }

    @Override
    public AnimalsByEnclosure getAnimalsByEnclosure(int id) {
        return animalRepository.getAnimalsByEnclosure(id).orElseThrow();
    }

    @Override
    public Collection<AnimalsByEnclosure> getAnimalsByEnclosure() {
        return animalRepository.getAnimalsByEnclosure();
    }
}
