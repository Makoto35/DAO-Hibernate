package ru.netology.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.netology.dao.entity.Person;
import ru.netology.dao.entity.PersonId;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, PersonId> {

    //поиск по городу
    List<Person> findByCityOfLiving(String city);

    //поиск по возрасту (меньше указанного, отсортировано по возрастанию)
    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    //поиск по имени и фамилии (возвращает Optional)
    Optional<Person> findByNameAndSurname(String name, String surname);

    //доп метод для поиска пользователей из MOSCOW (только name и surname)
    @Query("SELECT p.name, p.surname FROM Person p WHERE p.cityOfLiving = 'Moscow'")
    List<Object[]> findNameSurnameByCityOfLivingMoscow();

    //доп метод для поиска пользователей старше указанного возраста
    @Query("SELECT p FROM Person p WHERE p.age > :age ORDER BY p.age DESC")
    List<Person> findPersonsOlderThan(@Param("age") int age);

}