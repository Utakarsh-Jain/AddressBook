/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC3
 * Description:
 * Verifies the AddressBookService contract. These tests make sure the
 * interface keeps the expected CRUD operations and that the default
 * implementation satisfies it.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook.service;

import com.addressbook.dto.AddressBookDTO;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AddressBookServiceTest {

    /*
     * Every service bean must be assignable to the interface so the
     * controller can depend on the abstraction, not the implementation.
     */
    @Test
    void testImplementationSatisfiesInterface() {

        assertTrue(
                AddressBookService.class.isAssignableFrom(
                        AddressBookServiceImpl.class
                )
        );
    }

    /*
     * The interface must expose exactly the five CRUD operations used by
     * the controller. Checking signatures guards against accidental
     * breaking changes.
     */
    @Test
    void testInterfaceDeclaresExpectedOperations() throws Exception {

        assertNotNull(AddressBookService.class.getDeclaredMethod(
                "getAllContacts"
        ));
        assertEquals(
                List.class,
                AddressBookService.class
                        .getDeclaredMethod("getAllContacts")
                        .getReturnType()
        );

        assertEquals(
                AddressBookDTO.class,
                AddressBookService.class
                        .getDeclaredMethod("getContactById", int.class)
                        .getReturnType()
        );

        assertEquals(
                AddressBookDTO.class,
                AddressBookService.class
                        .getDeclaredMethod("createContact", AddressBookDTO.class)
                        .getReturnType()
        );

        assertEquals(
                AddressBookDTO.class,
                AddressBookService.class
                        .getDeclaredMethod(
                                "updateContact",
                                int.class,
                                AddressBookDTO.class
                        )
                        .getReturnType()
        );

        assertEquals(
                String.class,
                AddressBookService.class
                        .getDeclaredMethod("deleteContact", int.class)
                        .getReturnType()
        );
    }
}
