import Client.Client;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;


import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void testValidClientCreation() {
        // Валидные данные
        String firstName = "John";
        String lastName = "Doe";
        LocalDate birthDate = LocalDate.of(1990, 1, 1);
        String email = "john.doe@example.com";
        String mobile = "1234567890";
        String password = "1";


        Client client = new Client(firstName, lastName, birthDate, email, mobile, password);

        // Проверки
        assertNotNull(client);
        assertEquals(firstName, client.getFirstName());
        assertEquals(lastName, client.getLastName());
        assertEquals(birthDate, client.getBirthDate());
        assertEquals(email, client.getEmail());
        assertEquals(mobile, client.getMobile());
    }

    @Test
    void testInvalidClientCreation() {
        // Невалидные данные
        String firstName = "John";
        String lastName = "Doe";
        LocalDate birthDate = LocalDate.now();
        String email = "invalid_email";
        String mobile = "123";
        String password = "1";

        assertThrows(IllegalArgumentException.class, () ->
                new Client(firstName, lastName, birthDate, email, mobile, password)
        );
    }

}
