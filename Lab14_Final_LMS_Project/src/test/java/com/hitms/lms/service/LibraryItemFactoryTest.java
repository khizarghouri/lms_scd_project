package com.hitms.lms.service;

import com.hitms.lms.model.DVD;
import com.hitms.lms.model.LibraryItem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryItemFactoryTest {

    @Test
    void createsCorrectSubtype() {
        LibraryItem item = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        assertEquals(DVD.class, item.getClass());
        assertEquals(7, item.getLoanPeriodDays());
    }

    @Test
    void unknownTypeThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem("vinyl", "Abbey Road", "V-001"));
    }
}
