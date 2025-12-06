package com.vrc.backend.service;

import com.vrc.backend.dto.ContactRequest;
import com.vrc.backend.model.Contact;
import com.vrc.backend.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repo;

    public ContactService(ContactRepository repo) {
        this.repo = repo;
    }

    public Contact save(ContactRequest req) {
        Contact c = new Contact();
        c.setName(req.name);
        c.setEmail(req.email);
        c.setSubject(req.subject);
        c.setMessage(req.message);
        return repo.save(c);
    }

    public List<Contact> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
