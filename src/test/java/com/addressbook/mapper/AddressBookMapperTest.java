/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC3
 * Description:
 * Tests both directions of AddressBookMapper: DTO to Model and
 * Model to DTO, including id handling.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook.mapper;

import com.addressbook.dto.AddressBookDTO;
import com.addressbook.model.AddressBook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddressBookMapperTest {

    /*
     * toModel() must copy the contact details and apply the id supplied
     * by the service layer.
     */
    @Test
    void testToModel() {

        AddressBookDTO dto = new AddressBookDTO(
                "Utakarsh",
                "Jain",
                "9876543210"
        );

        AddressBook model = AddressBookMapper.toModel(dto, 5);

        assertEquals(5, model.getId());
        assertEquals("Utakarsh", model.getFirstName());
        assertEquals("Jain", model.getLastName());
        assertEquals("9876543210", model.getPhoneNumber());
    }

    /*
     * toDTO() must copy the contact details and include the model id in
     * the API response.
     */
    @Test
    void testToDTO() {

        AddressBook model = new AddressBook(
                9,
                "Rahul",
                "Sharma",
                "9876500000"
        );

        AddressBookDTO dto = AddressBookMapper.toDTO(model);

        assertEquals(9, dto.getId());
        assertEquals("Rahul", dto.getFirstName());
        assertEquals("Sharma", dto.getLastName());
        assertEquals("9876500000", dto.getPhoneNumber());
    }

    /*
     * Converting a DTO to a model and back must not lose any field.
     */
    @Test
    void testRoundTripPreservesData() {

        AddressBookDTO original = new AddressBookDTO(
                "Amit",
                "Verma",
                "9000000000"
        );

        AddressBookDTO mapped = AddressBookMapper.toDTO(
                AddressBookMapper.toModel(original, 3)
        );

        assertEquals(3, mapped.getId());
        assertEquals(original.getFirstName(), mapped.getFirstName());
        assertEquals(original.getLastName(), mapped.getLastName());
        assertEquals(original.getPhoneNumber(), mapped.getPhoneNumber());
    }
}
