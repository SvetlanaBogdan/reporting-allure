package ru.netology.delivery.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

public class DataGenerator {
    private DataGenerator() {
    }

    private static Faker faker = new Faker(new Locale("ru"));
    private static Random random = new Random();

    // список разрешённых городов
    private static String[] cities = {
            "Москва",
            "Санкт-Петербург",
            "Казань",
            "Нижний Новгород",
            "Екатеринбург",
            "Самара",
            "Ростов-на-Дону",
            "Краснодар",
            "Воронеж",
            "Пермь"
    };

    public static String generateDate(int days) {
        return LocalDate.now().plusDays(days)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static UserInfo generateUser() {
        return new UserInfo(
                generateCity(),
                faker.name().fullName(),
                "+7" + faker.number().digits(10)
        );
    }

    // генерация только валидного города
    public static String generateCity() {
        return cities[random.nextInt(cities.length)];
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}