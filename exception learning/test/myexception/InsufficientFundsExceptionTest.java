package myexception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InsufficientFundsExceptionTest {

    InsufficientFundsException exception;

    @BeforeEach
    public void setup(){
        exception = new InsufficientFundsException("Insufficient funds.");
    }

    @Test
    public void testThatExceptionReturnsTheMessagePassedToItsConstructor(){

        assertEquals("Insufficient funds.", exception.getMessage());
    }
}
