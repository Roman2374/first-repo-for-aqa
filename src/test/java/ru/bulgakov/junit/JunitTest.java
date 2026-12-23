package ru.bulgakov.junit;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class JunitTest {

    @Tags(@Tag("unit"))
    @ParameterizedTest
    @MethodSource("wordLetterCountProvider")
    void paramTest(String name, int count) {
        System.out.println("Имя: " + name + ", кол-во букв: " + count);
    }

    static Stream<Arguments> wordLetterCountProvider() {
        return Stream.of(
                Arguments.of("Vlad", 4),
                Arguments.of("Masha", 5),
                Arguments.of("Donald Trump", 11)
        );
    }
}
