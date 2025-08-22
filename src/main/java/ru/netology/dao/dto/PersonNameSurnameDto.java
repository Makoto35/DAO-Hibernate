package ru.netology.dao.dto;

public class PersonNameSurnameDto {
    private String name;
    private String surname;

    public PersonNameSurnameDto(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }
}