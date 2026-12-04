/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC3
 * Description:
 * Tests the ContactNotFoundException to ensure it behaves as a runtime
 * exception and exposes the message supplied by the service layer.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContactNotFoundExceptionTest {

    /*
     * The message passed to the constructor must be available through
     * getMessage() so the global handler can return it to the client.
     */
    @Test
    void testConstructorStoresMessage() {

        ContactNotFoundException exception =
                new ContactNotFoundException("Contact not found with ID: 99");

        assertEquals(
                "Contact not found with ID: 99",
                exception.getMessage()
        );
    }

    /*
     * The exception must be unchecked so service code can throw it without
     * declaring it in method signatures.
     */
    @Test
    void testIsRuntimeException() {

        ContactNotFoundException exception =
                new ContactNotFoundException("missing");

        assertTrue(exception instanceof RuntimeException);
    }

    /*
     * Throwing and catching the exception should preserve the same instance.
     */
    @Test
    void testExceptionCanBeThrownAndCaught() {

        ContactNotFoundException thrown = assertThrows(
                ContactNotFoundException.class,
                () -> {
                    throw new ContactNotFoundException("not found");
                }
        );

        assertEquals("not found", thrown.getMessage());
    }
}
