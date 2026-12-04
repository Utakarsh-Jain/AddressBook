/*
 * Project Name: Address Book Application
 * Use Case: Section 2 - UC3
 * Description:
 * Tests that GlobalExceptionHandler converts a ContactNotFoundException
 * into an HTTP 404 response with the expected error body.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook.exception;

import org.junit.jupiter.api.Test;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    /*
     * A missing contact must produce a 404 status with a stable error
     * code and the original exception message.
     */
    @Test
    void testHandleContactNotFoundReturns404() {

        ContactNotFoundException exception =
                new ContactNotFoundException("Contact not found with ID: 42");

        ResponseEntity<Map<String, String>> response =
                handler.handleContactNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        Map<String, String> body = response.getBody();
        assertNotNull(body);
        assertEquals("Contact Not Found", body.get("error"));
        assertEquals(
                "Contact not found with ID: 42",
                body.get("message")
        );
    }
}
