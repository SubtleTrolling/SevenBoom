package methods;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SevenBoomTest {

    @Test
    void returnsBoomWhenArrayContainsSeven() {
        // Arrange
        int[] numbers = {1, 2, 7, 4};

        // Act
        String result = SevenBoom.sevenBoom(numbers);

        // Assert
        assertEquals("BOOOOOOM!!!!", result);
    }

    @Test
    void returnsBoomWhenNumberContainsSevenDigit() {
        // Arrange
        int[] numbers = {97};

        // Act
        String result = SevenBoom.sevenBoom(numbers);

        // Assert
        assertEquals("BOOOOOOM!!!!", result);
    }

    @Test
    void returnsNoBoomWhenArrayDoesNotContainSeven() {
        // Arrange
        int[] numbers = {1, 2, 3, 5, 96};

        // Act
        String result = SevenBoom.sevenBoom(numbers);

        // Assert
        assertEquals("No boom here :/", result);
    }

    @Test
    void returnsNoBoomForEmptyArray() {
        // Arrange
        int[] numbers = {};

        // Act
        String result = SevenBoom.sevenBoom(numbers);

        // Assert
        assertEquals("No boom here :/", result);
    }
}
