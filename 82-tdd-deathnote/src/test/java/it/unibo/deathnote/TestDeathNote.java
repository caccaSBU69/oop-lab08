package it.unibo.deathnote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.unibo.deathnote.imp.ImpDeathNote;

class TestDeathNote {

    private static final long TEST_CAUSE_TIME_LIMIT = 40;
    private static final long TEST_DETAILS_TIME_LIMIT = 6400;
    private static final String NAME_FOR_TEST = "Daniele";
    private static final String NAME_FOR_TEST1 = "Martina";
    private static final String CAUSE_OF_DEATH = "Karting accident";
    private static final String DETAIL_OF_DEATH = "Ran for too long";

    private ImpDeathNote book;

    /**
     * Configuration step: this is performed BEFORE each test.
     */
    @BeforeEach
    void setUp() {
        this.book = new ImpDeathNote();
    }

    /**
     * check that the exceptions are thrown correctly, that their type 
     * is the expected one, and that the message is not null, empty,
     *  or blank.
     */
    @Test 
    void testGetRule() {
        final IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
             book.getRule(0);
            });
        assertNotEquals("", e.getMessage());
        assertNotEquals(null, e.getMessage());
    }

    @Test 
    void testRule() {
        for (final String s : book.RULES) {
            assertNotEquals("", s);
            assertNotEquals(null, s);
        }
    }

    @Test 
    void testWriteName() {
        assertFalse(book.isNameWritten(NAME_FOR_TEST));
        book.writeName(NAME_FOR_TEST);
        assertTrue(book.isNameWritten(NAME_FOR_TEST));
    }

    @Test 
    void testDeath() throws InterruptedException {
        assertThrows(IllegalStateException.class, () -> {
             book.writeDeathCause("Cacca");
            });
        book.writeName(NAME_FOR_TEST);
        assertEquals("Heart attack", book.getDeathCause(NAME_FOR_TEST));
        book.writeName(NAME_FOR_TEST1);
        assertTrue(book.writeDeathCause(CAUSE_OF_DEATH));
        assertEquals(CAUSE_OF_DEATH, book.getDeathCause(NAME_FOR_TEST1));
        Thread.sleep(TEST_CAUSE_TIME_LIMIT);
        book.writeDeathCause("Cacca");
        assertEquals(CAUSE_OF_DEATH, book.getDeathCause(NAME_FOR_TEST1));
    }

    @Test 
    void testDeathDetail() throws InterruptedException { 
        assertThrows(IllegalStateException.class, () -> {
             book.writeDetails("DETAIL_OF_DEATH");
            });
        book.writeName(NAME_FOR_TEST);
        assertEquals("", book.getDeathDetails(NAME_FOR_TEST));
        assertTrue(book.writeDetails(DETAIL_OF_DEATH));
        assertEquals(DETAIL_OF_DEATH, book.getDeathDetails(NAME_FOR_TEST));
        book.writeName(NAME_FOR_TEST1);
        Thread.sleep(TEST_DETAILS_TIME_LIMIT);
        book.writeDetails("Popo");
        assertEquals("", book.getDeathDetails(NAME_FOR_TEST1));
    }
}
