package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExceptionTest {

    @Test
    public void testCourseNotFoundExceptionWithMessage() {
        String message = "Course not found";
        CourseNotFoundException exception =
                assertThrows(CourseNotFoundException.class, () -> {
                    throw new CourseNotFoundException(message);
                });

        assertEquals(message, exception.getMessage());
    }

    @Test
    public void testCourseNotFoundExceptionWithMessageAndCause() {
        String message = "Course not found";
        Throwable cause = new IllegalArgumentException("Invalid input");

        CourseNotFoundException exception =
                assertThrows(CourseNotFoundException.class, () -> {
                    throw new CourseNotFoundException(message, cause);
                });

        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
