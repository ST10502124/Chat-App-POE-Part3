/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author jerem
 */
public class ProgPOEFinalIT {
    
    public ProgPOEFinalIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class ProgPOEFinal.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        ProgPOEFinal.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of login method, of class ProgPOEFinal.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        boolean expResult = false;
        boolean result = ProgPOEFinal.login();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sendMessages method, of class ProgPOEFinal.
     */
    @Test
    public void testSendMessages() {
        System.out.println("sendMessages");
        ProgPOEFinal.sendMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getValidRecipient method, of class ProgPOEFinal.
     */
    @Test
    public void testGetValidRecipient() {
        System.out.println("getValidRecipient");
        String expResult = "";
        String result = ProgPOEFinal.getValidRecipient();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of generateID method, of class ProgPOEFinal.
     */
    @Test
    public void testGenerateID() {
        System.out.println("generateID");
        String expResult = "";
        String result = ProgPOEFinal.generateID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of createHash method, of class ProgPOEFinal.
     */
    @Test
    public void testCreateHash() {
        System.out.println("createHash");
        String id = "";
        String message = "";
        int index = 0;
        String expResult = "";
        String result = ProgPOEFinal.createHash(id, message, index);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showSentMessages method, of class ProgPOEFinal.
     */
    @Test
    public void testShowSentMessages() {
        System.out.println("showSentMessages");
        ProgPOEFinal.showSentMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showStoredMessages method, of class ProgPOEFinal.
     */
    @Test
    public void testShowStoredMessages() {
        System.out.println("showStoredMessages");
        ProgPOEFinal.showStoredMessages();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of longestMessage method, of class ProgPOEFinal.
     */
    @Test
    public void testLongestMessage() {
        System.out.println("longestMessage");
        ProgPOEFinal.longestMessage();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByID method, of class ProgPOEFinal.
     */
    @Test
    public void testSearchByID() {
        System.out.println("searchByID");
        ProgPOEFinal.searchByID();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchByRecipient method, of class ProgPOEFinal.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        ProgPOEFinal.searchByRecipient();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteByHash method, of class ProgPOEFinal.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        ProgPOEFinal.deleteByHash();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReport method, of class ProgPOEFinal.
     */
    @Test
    public void testDisplayReport() {
        System.out.println("displayReport");
        ProgPOEFinal.displayReport();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
