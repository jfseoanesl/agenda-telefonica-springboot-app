package com.agenda.agenda_telefonica.data;

import com.agenda.agenda_telefonica.model.Contacto;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ContactoRepository {

    // Uso HashMap para búsquedas eficientes por ID
    private final Map<Long, Contacto> contactos = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ContactoRepository() {
        // Datos de ejemplo iniciales
        agregarContacto(new Contacto(null, "Juan Pérez", "555-0101", "juan@email.com"));
        agregarContacto(new Contacto(null, "María García", "555-0102", "maria@email.com"));
        agregarContacto(new Contacto(null, "Carlos López", "555-0103", "carlos@email.com"));
    }

    public Contacto agregarContacto(Contacto contacto) {
        Long id = idGenerator.getAndIncrement();
        contacto.setId(id);
        contactos.put(id, contacto);
        return contacto;
    }

    public List<Contacto> obtenerTodos() {
        return new ArrayList<>(contactos.values());
    }

    public Optional<Contacto> obtenerPorId(Long id) {
        return Optional.ofNullable(contactos.get(id));
    }

    public boolean eliminarContacto(Long id) {
        return contactos.remove(id) != null;
    }

    public int contarContactos() {
        return contactos.size();
    }
}