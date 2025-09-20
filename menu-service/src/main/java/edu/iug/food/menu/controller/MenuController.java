package edu.iug.food.menu.controller;

import edu.iug.food.menu.dto.ItemDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/items")
public class MenuController {

    private final Map<String, ItemDto> items = new ConcurrentHashMap<>();

    public MenuController() {
        items.put("i-100", new ItemDto("i-100","r-123","Margherita Pizza","Tomato, mozzarella, basil",9.95,true, Instant.now().toString()));
        items.put("i-210", new ItemDto("i-210","r-123","Pepperoni Pizza","Pepperoni, mozzarella",11.95,true, Instant.now().toString()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> getItem(@PathVariable String id) {
        var item = items.get(id);
        if (item == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(item);
    }
}
