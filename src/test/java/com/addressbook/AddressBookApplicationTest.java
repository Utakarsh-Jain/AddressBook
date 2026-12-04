/*
 * Project Name: Address Book Application
 * Use Case: Section 1 - UC1
 * Description:
 * Verifies that the Spring Boot application context loads successfully.
 * This is the test counterpart of the AddressBookApplication main class.
 *
 * Name: Utakarsh Jain
 * Date: 13/11/2026
 */

package com.addressbook;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/*
 * @SpringBootTest boots the complete application context so that
 * any wiring or configuration problems are caught during the build.
 */
@SpringBootTest
class AddressBookApplicationTest {

    /*
     * If the application context fails to start, this test fails and
     * the build stops, which keeps broken configuration out of main.
     */
    @Test
    void contextLoads() {
        // Context startup is validated by the test framework.
    }
}
