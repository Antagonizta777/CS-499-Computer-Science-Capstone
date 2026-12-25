package edu.snhu.cs499.contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    // [Java-1] The repository contract separates persistence decisions from
    // contact validation and lets in-memory or SQLite implementations share behavior.
    void add(Contact contact);

    Optional<Contact> findById(String contactId);

    boolean deleteById(String contactId);

    List<Contact> list();

    boolean update(Contact contact);
}
