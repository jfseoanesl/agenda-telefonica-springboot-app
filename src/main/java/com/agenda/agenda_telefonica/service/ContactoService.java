package com.agenda.agenda_telefonica.service;

import com.agenda.agenda_telefonica.data.ContactoRepository;
import com.agenda.agenda_telefonica.model.Contacto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    public Contacto agregarContacto(Contacto contacto) {
        // Validaciones básicas
        if (contacto.getNombre() == null || contacto.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (contacto.getTelefono() == null || contacto.getTelefono().trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio");
        }

        return contactoRepository.agregarContacto(contacto);
    }

    public List<Contacto> obtenerTodosLosContactos() {
        return contactoRepository.obtenerTodos();
    }

    public Optional<Contacto> obtenerContactoPorId(Long id) {
        return contactoRepository.obtenerPorId(id);
    }

    public boolean eliminarContacto(Long id) {
        return contactoRepository.eliminarContacto(id);
    }

    public int contarContactos() {
        return contactoRepository.contarContactos();
    }
}
