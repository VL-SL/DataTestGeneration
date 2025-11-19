package ru.vladislav.naujava.repository;

import org.springframework.stereotype.Component;
import ru.vladislav.naujava.entity.Person;

import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

@Component
public class PersonRepository implements CrudRepository<Person, Long>{

    private final List<Person> personContainer;

    public PersonRepository(List<Person> personContainer) {
        this.personContainer = personContainer;
    }

    @Override
    public void create(Person person) {
        boolean exists = personContainer.stream()
                .anyMatch(p -> p.getId().equals(person.getId()));

        if (exists) {
            throw new IllegalArgumentException("Человек с таким ID" + person.getId() + " уже существует");
        }

        personContainer.add(person);
        System.out.println("Создан: " + person);
    }

    @Override
    public Person read(Long id) {
        Optional<Person> person = personContainer.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        if (person.isPresent()) {
            System.out.println("Результат: " + person.get());
            return person.get();
        } else {
            System.out.println("Человек с ID: " + id + " не найден");
            return null;
        }
    }

    @Override
    public void update(Person person) {
        ListIterator<Person> iterator = personContainer.listIterator();

        while (iterator.hasNext()) {
            Person current = iterator.next();
            if (current.getId().equals(person.getId())) {
                iterator.set(person);
                System.out.println("Обновлен: " + person);
                return;
            }
        }
        System.out.println("Человек с ID: " + person.getId() + " не найден");
    }

    @Override
    public void delete(Long id) {
        boolean removed = personContainer.removeIf(p -> p.getId().equals(id));

        if (removed) {
            System.out.println("Удален человек с ID: " + id);
        } else {
            System.out.println("Человек с ID: " + id + " не найден");
        }
    }
}
