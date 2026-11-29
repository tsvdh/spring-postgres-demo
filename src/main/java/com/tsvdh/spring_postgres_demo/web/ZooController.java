package com.tsvdh.spring_postgres_demo.web;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.Enclosure;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import com.tsvdh.spring_postgres_demo.shared.model.request.AnimalRequest;
import com.tsvdh.spring_postgres_demo.shared.model.request.EnclosureRequest;
import com.tsvdh.spring_postgres_demo.shared.service.ZooService;
import com.tsvdh.spring_postgres_demo.shell.ZooServiceManager;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/zoo")
public class ZooController {

    private final ZooServiceManager zooServiceManager;

    private ZooService getService() {
        return zooServiceManager.getService();
    }

    @GetMapping("animals/{id}")
    public Animal getAnimal(@PathVariable int id) {
        return zooServiceManager.getService().getAnimal(id);
    }

    @GetMapping("animals/all")
    public Collection<Animal> getAnimals() {
        return zooServiceManager.getService().getAnimals();
    }

    @PostMapping("animals/add")
    public int updateAnimal(@RequestBody AnimalRequest animalRequest) {
        return zooServiceManager.getService().addAnimal(animalRequest);
    }

    @PutMapping("animals/update")
    public void addAnimal(@RequestBody Animal newAnimal) {
        zooServiceManager.getService().updateAnimal(newAnimal);
    }

    @DeleteMapping("animals/delete")
    public void deleteAnimal(@RequestParam int id) {
        zooServiceManager.getService().deleteAnimal(id);
    }

    @GetMapping("enclosures/{id}")
    public Enclosure getEnclosure(@PathVariable int id) {
        return zooServiceManager.getService().getEnclosure(id);
    }

    @GetMapping("enclosures/all")
    public Collection<Enclosure> getEnclosures() {
        return zooServiceManager.getService().getEnclosures();
    }

    @PostMapping("enclosures/add")
    public int addEnclosure(@RequestBody EnclosureRequest enclosureRequest) {
        return zooServiceManager.getService().addEnclosure(enclosureRequest);
    }

    @PutMapping("enclosures/update")
    public void updateEnclosure(@RequestBody Enclosure newEnclosure) {
        zooServiceManager.getService().updateEnclosure(newEnclosure);
    }

    @DeleteMapping("enclosures/delete")
    public void deleteEnclosure(@RequestParam int id) {
        zooServiceManager.getService().deleteEnclosure(id);
    }

    @GetMapping("animals/group-by-enclosure/{id}")
    public AnimalsByEnclosure getAnimalsByEnclosure(@PathVariable int id) {
        return zooServiceManager.getService().getAnimalsByEnclosure(id);
    }

    @GetMapping("animals/group-by-enclosure/all")
    public Collection<AnimalsByEnclosure> getAnimalsByEnclosure() {
        return zooServiceManager.getService().getAnimalsByEnclosure();
    }
}
