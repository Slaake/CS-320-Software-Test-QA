package ContactService;

/**
 * Created by: Shirl Lakeway
 * Date: 12/6/2026
 * CS-320: Software Test Automation & QA
 * Module 6 Project One
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

        @Test
        public void testAddContact() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                assertEquals(contact, service.getContact("1"));
        }

        @Test
        public void testDuplicateContactId() {

                ContactService service = new ContactService();

                Contact contact1 = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                Contact contact2 = new Contact(
                                "1",
                                "Jane",
                                "Doe",
                                "0987654321",
                                "456 Oak Street");

                service.addContact(contact1);
                assertThrows(IllegalArgumentException.class, () -> service.addContact(contact2));
        }

        @Test
        public void testDeleteContact() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                service.deleteContact("1");
                assertNull(service.getContact("1"));
        }

        @Test
        public void testUpdateFirstName() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                service.updateFirstName("1", "James");
                assertEquals("James", service.getContact("1").getFirstName());
        }

        @Test
        public void testUpdateLastName() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                service.updateLastName("1", "Jones");
                assertEquals("Jones", service.getContact("1").getLastName());
        }

        @Test
        public void testUpdatePhoneNumber() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                service.updatePhoneNumber("1", "0987654321");
                assertEquals("0987654321", service.getContact("1").getPhoneNumber());
        }

        @Test
        public void testUpdateAddress() {

                ContactService service = new ContactService();

                Contact contact = new Contact(
                                "1",
                                "John",
                                "Smith",
                                "1234567890",
                                "123 Main Street");

                service.addContact(contact);
                service.updateAddress("1", "456 Oak Street");

                assertEquals("456 Oak Street", service.getContact("1").getAddress());
        }
}