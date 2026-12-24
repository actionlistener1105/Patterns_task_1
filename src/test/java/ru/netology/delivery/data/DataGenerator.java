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

    public static String generateDate(int days) {
        // TODO: добавить логику для объявления переменной date и задания её значения, для генерации строки с датой
        // Вы можете использовать класс LocalDate и его методы для получения и форматирования даты
        String pattern = "dd.MM.yyyy";
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));
    }


        // TODO: добавить логику для объявления переменной city и задания её значения, генерацию можно выполнить
        // с помощью Faker, либо используя массив валидных городов и класс Random
    public static String generateCity() {
        String[] cities = {
                "Москва", "Санкт-Петербург", "Архангельск", "Астрахань", "Белгород",
                "Брянск", "Владимир", "Волгоград", "Вологда", "Воронеж",
                "Иваново", "Иркутск", "Калининград", "Калуга", "Кемерово",
                "Киров", "Кострома", "Краснодар", "Красноярск", "Курган",
                "Курск", "Липецк", "Магадан", "Мурманск", "Нижний Новгород",
                "Великий Новгород", "Новосибирск", "Омск", "Оренбург", "Орёл",
                "Пенза", "Псков", "Ростов-на-Дону", "Рязань", "Самара",
                "Саратов", "Южно-Сахалинск", "Екатеринбург", "Смоленск", "Тамбов",
                "Тверь", "Томск", "Тула", "Тюмень", "Ульяновск",
                "Челябинск", "Ярославль"
        };
        return cities[new Random().nextInt(cities.length)];
    }

    public static String generateName(Faker faker) {
        // TODO: добавить логику для объявления переменной name и задания её значения, для генерации можно
        // использовать Faker
        return faker.name().fullName();
    }

    public static String generatePhone(Faker faker) {
        // TODO: добавить логику для объявления переменной phone и задания её значения, для генерации можно
        // использовать Faker

        String digits = faker.phoneNumber().phoneNumber()
                .replaceAll("[^+\\d]", "");
        if (digits.startsWith("8")) {
            digits = "+7" + digits.substring(1);
        } else if (digits.startsWith("7")) {
            digits = "+" + digits;
        }
        return digits;
    }

    public static class Registration {
        private static Faker faker;

        private Registration() {
        }

        public static UserInfo generateUser(String locale) {
            faker = new Faker(new Locale(locale));
            // TODO: добавить логику для создания пользователя user с использованием методов generateCity(faker),
            // generateName(faker), generatePhone(faker)
            Faker faker = new Faker(new Locale(locale));
            String city = generateCity();
            String name = generateName(faker);
            String phone = generatePhone(faker);
            return new UserInfo(city, name, phone);
        }
    }

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }
}
