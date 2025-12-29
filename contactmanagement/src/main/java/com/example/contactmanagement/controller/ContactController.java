package com.example.contactmanagement.controller;

import com.example.contactmanagement.model.Contact;
import com.example.contactmanagement.service.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    // ======================
    // POST /contacts
    // ======================
    @PostMapping
    public ResponseEntity<String> addContact(@RequestBody Contact contact) {

        if (contact.getName() == null || contact.getPhone() == null) {
            return ResponseEntity.badRequest().body("Invalid contact data");
        }

        service.addContact(contact);
        return ResponseEntity.ok("Contact added successfully");
    }

    // ======================
    // GET /contacts
    // ======================
    @GetMapping
    public List<Contact> getContacts() {
        return service.getAllContacts();
    }

    // ======================
    // PUT /contacts/{id}
    // ======================
    @PutMapping("/{id}")
    public ResponseEntity<String> updateContact(
            @PathVariable int id,
            @RequestBody Map<String, String> payload) {

        String name = payload.get("name");
        String phone = payload.get("phone");

        if (name == null || phone == null) {
            return ResponseEntity.badRequest().body("Invalid update data");
        }

        Contact updated = new Contact();
        updated.setName(name);
        updated.setPhone(phone);

        boolean success = service.updateContact(id, updated);

        return success
                ? ResponseEntity.ok("Contact updated successfully")
                : ResponseEntity.status(404).body("Contact not found");
    }

    // ======================
    // DELETE /contacts/{id}
    // ======================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable int id) {

        boolean deleted = service.deleteContact(id);

        return deleted
                ? ResponseEntity.ok("Contact deleted successfully")
                : ResponseEntity.status(404).body("Contact not found");
    }
}
