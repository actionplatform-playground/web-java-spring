package com.actionplatformplayground.web_java_spring.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.actionplatformplayground.web_java_spring.core.NotFoundException;
import com.actionplatformplayground.web_java_spring.core.ValidationException;
import com.actionplatformplayground.web_java_spring.dto.Item;
import com.actionplatformplayground.web_java_spring.repository.ItemRepository;
import org.junit.jupiter.api.Test;

class ItemServiceTest {
    private final ItemService service = new ItemService(new ItemRepository());

    @Test
    void createsAndGetsWithoutHttp() {
        Item item = service.create(" pen ");
        assertEquals("pen", item.name());
        assertEquals(item, service.get(item.id()));
        assertEquals(1, service.list().size());
    }

    @Test
    void refusesBadNamesAndUnknownIds() {
        assertThrows(ValidationException.class, () -> service.create(""));
        assertThrows(ValidationException.class, () -> service.create("x".repeat(41)));
        assertThrows(NotFoundException.class, () -> service.get(1));
    }
}
