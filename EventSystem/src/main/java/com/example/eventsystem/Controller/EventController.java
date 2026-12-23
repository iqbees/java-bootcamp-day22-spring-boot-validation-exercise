package com.example.eventsystem.Controller;

import com.example.eventsystem.Api.ApiResponse;
import com.example.eventsystem.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    private final List<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<List<Event>> getEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addEvent(@RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        if (event.getStartDate().isAfter(event.getEndDate())) {
            return ResponseEntity.status(400).body(new ApiResponse("Start date should be before end date"));
        }

        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<ApiResponse> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        if (event.getStartDate().isAfter(event.getEndDate())) {
            return ResponseEntity.status(400).body(new ApiResponse("Start date should be before end date"));
        }

        events.set(index, event);
        return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<ApiResponse> deleteEvent(@PathVariable int index) {
        events.remove(index);
        return ResponseEntity.status(200).body(new ApiResponse("Event deleted successfully"));
    }

    @PutMapping("/change-capacity/{index}/{capacity}")
    public ResponseEntity<ApiResponse> changeEventCapacity(@PathVariable int index, @PathVariable int capacity) {
        Event event = events.get(index);
        event.setCapacity(capacity);
        return ResponseEntity.status(200).body(new ApiResponse("Event capacity updated successfully"));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getEventById(@PathVariable String id) {
        for (Event event : events) {
            if (event.getId().equals(id)) {
                return ResponseEntity.status(200).body(event);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found with that ID"));
    }
}