package ContactService;

/**
 * Created by: Shirl Lakeway
 * Date: 12/6/2026
 * CS-320: Software Test Automation & QA
 * Module 6 Project One
 */

import java.util.HashMap;

public class ContactService {

    private final HashMap<String, Contact> contacts;

    public ContactService() {
        contacts = new HashMap<>();
    }

    public void addContact(Contact contact) {

        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                    "A contact with this ID already exists.");
        }

        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }

        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }

        contact.setLastName(lastName);
    }

    public void updatePhoneNumber(String contactId, String phoneNumber) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }

        contact.setPhoneNumber(phoneNumber);
    }

    public void updateAddress(String contactId, String address) {

        Contact contact = contacts.get(contactId);

        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        
        contact.setAddress(address);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}