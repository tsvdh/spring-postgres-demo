package com.tsvdh.spring_postgres_demo.shell;

import com.tsvdh.spring_postgres_demo.shared.model.Animal;
import com.tsvdh.spring_postgres_demo.shared.model.projection.AnimalsByEnclosure;
import com.tsvdh.spring_postgres_demo.shared.model.request.AnimalRequest;
import com.tsvdh.spring_postgres_demo.shared.service.ZooService;
import lombok.RequiredArgsConstructor;
import org.springframework.shell.core.command.annotation.Argument;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.CommandGroup;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Component
@RequiredArgsConstructor
@CommandGroup(name = "Animal commands", prefix = "animals")
public class AnimalCommands {

    private final ZooServiceManager zooServiceManager;

    private ZooService getService() {
        return zooServiceManager.getService();
    }

    @Command(name = "get", description = "Get animal")
    public void get(@Argument(index = 0, description = "index") int index) {
        IO.println(getService().getAnimal(index));
    }

    @Command(name = "get-all", description = "Get all animals")
    public void getAll() {
        getService().getAnimals().forEach(IO::println);
    }

    @Command(name = "add", description = "Add animal")
    public void add(@Argument(index = 0, description = "enclosure_id") int enclosure_id,
                    @Argument(index = 1, description = "type") String type,
                    @Argument(index = 2, description = "weight") int weight,
                    @Argument(index = 3, description = "hunger") int hunger
    ) {
        int newId = getService().addAnimal(new AnimalRequest(enclosure_id, type, weight, hunger));
        IO.println(newId);
    }

    @Command(name = "update", description = "Update animal")
    public void update(@Argument(index = 0, description = "id") int id,
                       @Argument(index = 1, description = "enclosure_id") int enclosure_id,
                       @Argument(index = 2, description = "type") String type,
                       @Argument(index = 3, description = "weight") int weight,
                       @Argument(index = 4, description = "hunger") int hunger
    ) {
        getService().updateAnimal(new Animal(id, enclosure_id, type, weight, hunger));
        IO.println("Success");
    }

    @Command(name = "delete", description = "Delete animal")
    public void delete(@Argument(index = 0, description = "id") int id) {
        getService().deleteAnimal(id);
        IO.println("Success");
    }

    @Command(name = "get-by-enclosure", description = "Get animals by enclosure")
    public void getByEnclosure(@Argument(index = 0, description = "id") int id) {
        AnimalsByEnclosure animalsByEnclosure = getService().getAnimalsByEnclosure(id);
        IO.println(animalsByEnclosure);
    }

    @Command(name = "get-all-by-enclosure", description = "Get all animals by enclosure")
    public void getAllByEnclosure() {
        Collection<AnimalsByEnclosure> animalsByEnclosure = getService().getAnimalsByEnclosure();
        animalsByEnclosure.forEach(IO::println);
    }
}
