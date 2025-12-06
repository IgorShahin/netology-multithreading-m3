package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PhoneBookTest {
    private PhoneBook phoneBook;

    @BeforeEach
    public void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    @DisplayName("Первое добавление контакта возвращает 1")
    void shouldReturn1WhenFirstContactAdded() {
        int result = phoneBook.add("Иван", "123456");
        assertEquals(1, result);
    }

    @Test
    @DisplayName("Второй добавленный контакт увеличивает количество до 2")
    void shouldReturn2WhenSecondContactAdded() {
        phoneBook.add("Иван", "123456");
        int result = phoneBook.add("Мария", "789012");
        assertEquals(2, result);
    }

    @Test
    @DisplayName("Третий добавленный контакт увеличивает количество до 3")
    void shouldReturn3WhenThirdContactAdded() {
        phoneBook.add("Иван", "123456");
        phoneBook.add("Мария", "789012");
        int result = phoneBook.add("Петр", "345678");
        assertEquals(3, result);
    }
}
