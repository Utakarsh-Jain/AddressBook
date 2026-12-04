/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC1
 * Description:
 * Tests the AddressBook model, including both constructors and every
 * getter/setter used while storing contacts in memory.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressBookTest {

    /*
     * The default constructor must create an empty model whose fields are
     * filled in later by the mapper/service layer.
     */
    @Test
    void testDefaultConstructorAndSetters() {

        AddressBook contact = new AddressBook();

        contact.setId(1);
        contact.setFirstName("Utakarsh");
        contact.setLastName("Jain");
        contact.setPhoneNumber("9876543210");

        assertEquals(1, contact.getId());
        assertEquals("Utakarsh", contact.getFirstName());
        assertEquals("Jain", contact.getLastName());
        assertEquals("9876543210", contact.getPhoneNumber());
    }

    /*
     * The parameterized constructor must store all supplied values.
     */
    @Test
    void testParameterizedConstructor() {

        AddressBook contact = new AddressBook(
                2,
                "Rahul",
                "Sharma",
                "9876500000"
        );

        assertEquals(2, contact.getId());
        assertEquals("Rahul", contact.getFirstName());
        assertEquals("Sharma", contact.getLastName());
        assertEquals("9876500000", contact.getPhoneNumber());
    }
}
