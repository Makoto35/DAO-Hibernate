package ru.netology.dao.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.dao.dto.PersonNameSurnameDto;
import ru.netology.dao.entity.Person;
import ru.netology.dao.repository.PersonRepository;
import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    // Эндпоинт для поиска по городу
    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.getPersonsByCity(city);
    }

    // Эндпоинт для поиска пользователей из MOSCOW (только name и surname)
    @GetMapping("/from-moscow/names-only")
    public List<PersonNameSurnameDto> getFromMoscowNamesOnly() {
        return repository.getPersonsFromMoscowNamesOnly();
    }

    // Эндпоинт для поиска пользователей старше 27 лет
    @GetMapping("/older-than-27")
    public List<Person> getOlderThan27() {
        return repository.getPersonsOlderThan27();
    }
}