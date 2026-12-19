package ContactService;

/**
 * Created by: Shirl Lakeway
 * Date: 12/6/2026
 * CS-320: Software Test Automation & QA
 * Module 6 Project One
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

        @Test
        public void testValidContactCreation() {

                Contact contact = new Contact(
                                "123",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                assertEquals("123", contact.getContactId());
                assertEquals("John", contact.getFirstName());
                assertEquals("Smith", contact.getLastName());
                assertEquals("1234567890", contact.getPhoneNumber());
                assertEquals("123 Main Street", contact.getAddress());
        }

        @Test
        public void testNullContactId() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact(null, "John", "Smith", "1234567890", "123 Main Street"));
        }

        @Test
        public void testContactIdTooLong() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("12345678901", "John", "Smith", "1234567890", "123 Main Street"));
        }

        @Test
        public void testNullFirstName() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", null, "Smith", "1234567890", "123 Main Street"));
        }

        @Test
        public void testFirstNameTooLong() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "ABCDEFGHIJK", "Smith", "1234567890", "123 Main Street"));
        }

        @Test
        public void testNullLastName() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", null, "1234567890", "123 Main Street"));
        }

        @Test
        public void testLastNameTooLong() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", "ABCDEFGHIJK", "1234567890", "123 Main Street"));
        }

        @Test
        public void testNullPhoneNumber() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", "Smith", null, "123 Main Street"));
        }

        @Test
        public void testPhoneNumberNotTenDigits() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", "Smith", "12345", "123 Main Street"));
        }

        @Test
        public void testPhoneNumberContainsLetters() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", "Smith", "12345ABCDE", "123 Main Street"));
        }

        @Test
        public void testNullAddress() {
                assertThrows(IllegalArgumentException.class,
                                () -> new Contact("123", "John", "Smith", "1234567890", null));
        }

        @Test
        public void testAddressTooLong() {
                assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Smith", "1234567890",
                                "1234567890123456789012345678901"));
        }

        @Test
        public void testSetters() {

                Contact contact = new Contact(
                                "123",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                contact.setFirstName("James");
                contact.setLastName("Jones");
                contact.setPhoneNumber("0987654321");
                contact.setAddress("456 Oak Street");

                assertEquals("James", contact.getFirstName());
                assertEquals("Jones", contact.getLastName());
                assertEquals("0987654321", contact.getPhoneNumber());
                assertEquals("456 Oak Street", contact.getAddress());
        }
}