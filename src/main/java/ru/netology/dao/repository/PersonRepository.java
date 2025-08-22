package ru.netology.dao.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netology.dao.dto.PersonNameSurnameDto;
import ru.netology.dao.entity.Person;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Метод для поиска по городу (возвращает полные объекты)
    public List<Person> getPersonsByCity(String city) {
        return entityManager.createQuery(
                        "SELECT p FROM Person p WHERE p.cityOfLiving = :city",
                        Person.class)
                .setParameter("city", city)
                .getResultList();
    }

    // Метод для поиска пользователей из MOSCOW (только name и surname)
    public List<PersonNameSurnameDto> getPersonsFromMoscowNamesOnly() {
        List<Object[]> results = entityManager.createQuery(
                        "SELECT p.name, p.surname FROM Person p WHERE p.cityOfLiving = 'Moscow'",
                        Object[].class)
                .getResultList();

        return results.stream()
                .map(result -> new PersonNameSurnameDto((String) result[0], (String) result[1]))
                .collect(Collectors.toList());
    }

    // Метод для поиска пользователей старше 27 лет
    public List<Person> getPersonsOlderThan27() {
        return entityManager.createQuery(
                        "SELECT p FROM Person p WHERE p.age > 27 ORDER BY p.age DESC",
                        Person.class)
                .getResultList();
    }
}