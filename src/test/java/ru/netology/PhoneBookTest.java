package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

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

    @Test
    @DisplayName("findByNumber: возвращает имя, если номер существует")
    void shouldReturnNameWhenNumberExists() {
        phoneBook.add("Иван", "123456");

        String result = phoneBook.findByNumber("123456");

        assertEquals("Иван", result);
    }

    @Test
    @DisplayName("findByNumber: находит правильный контакт среди нескольких")
    void shouldFindCorrectContactWhenSeveralContactsExist() {
        phoneBook.add("Иван", "123456");
        phoneBook.add("Мария", "789012");

        String result = phoneBook.findByNumber("789012");

        assertEquals("Мария", result);
    }

    @Test
    @DisplayName("findByName: возвращает номер, если имя существует")
    void shouldReturnNumberWhenNameExists() {
        phoneBook.add("Иван", "123456");

        String result = phoneBook.findByName("Иван");

        assertEquals("123456", result);
    }

    @Test
    @DisplayName("findByName: находит правильный номер среди нескольких контактов")
    void shouldFindCorrectNumberWhenSeveralContactsExist() {
        phoneBook.add("Иван", "123456");
        phoneBook.add("Мария", "789012");

        String result = phoneBook.findByName("Мария");

        assertEquals("789012", result);
    }

    @Test
    @DisplayName("printAllNames: выводит имена в алфавитном порядке")
    void shouldPrintAllNamesInAlphabeticalOrder() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        phoneBook.add("Мария", "789012");
        phoneBook.add("Иван", "123456");
        phoneBook.add("Петр", "345678");
        phoneBook.printAllNames();

        String expectedOutput =
                "Иван" + System.lineSeparator() +
                        "Мария" + System.lineSeparator() +
                        "Петр" + System.lineSeparator();

        assertEquals(expectedOutput, outContent.toString());

        System.setOut(originalOut);
    }

    @Test
    @DisplayName("printAllNames: выводит одно имя, если контакт один")
    void shouldPrintSingleNameWhenOneContactExists() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        phoneBook.add("Иван", "123456");
        phoneBook.printAllNames();

        String expectedOutput = "Иван" + System.lineSeparator();
        assertEquals(expectedOutput, outContent.toString());

        System.setOut(originalOut);
    }
}
