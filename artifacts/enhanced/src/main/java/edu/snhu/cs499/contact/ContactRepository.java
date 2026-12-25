package edu.snhu.cs499.contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    void add(Contact contact);

    Optional<Contact> findById(String contactId);

    boolean deleteById(String contactId);

    List<Contact> list();

    boolean update(Contact contact);
}
