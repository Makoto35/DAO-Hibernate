package ru.netology.dao.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.dao.entity.Person;
import ru.netology.dao.repository.PersonRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    //поиск по городу
    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.findByCityOfLiving(city);
    }

    //поиск по возрасту (по возрастанию)
    @GetMapping("/by-age-less-than")
    public List<Person> getByAgeLessThan(@RequestParam int age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }

    //поиск по имени и фамилии (Optional)
    @GetMapping("/by-name-surname")
    public Optional<Person> getByNameSurname(@RequestParam String name, @RequestParam String surname) {
        return repository.findByNameAndSurname(name, surname);
    }

    //поиск пользователей из MOSCOW (name и surname)
    @GetMapping("/from-moscow/names-only")
    public List<Object[]> getFromMoscowNamesOnly() {
        return repository.findNameSurnameByCityOfLivingMoscow();
    }

    //поиск пользователей старше указанного возраста
    @GetMapping("/older-than")
    public List<Person> getOlderThan(@RequestParam int age) {
        return repository.findPersonsOlderThan(age);
    }

    //CRUD операции (демонстрация)
    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{name}/{surname}/{age}")
    public Optional<Person> getById(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {
        return repository.findByNameAndSurname(name, surname);
    }

    @PostMapping
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }

    @DeleteMapping("/{name}/{surname}/{age}")
    public void delete(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {
        //объект с составным ключом
        Person person = new Person();
        person.setName(name);
        person.setSurname(surname);
        person.setAge(age);

        //для удаления нужен полный объект с ключом
        repository.delete(person);
    }
}