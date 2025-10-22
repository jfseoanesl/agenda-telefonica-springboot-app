package com.agenda.agenda_telefonica.controller;

import com.agenda.agenda_telefonica.model.Contacto;
import com.agenda.agenda_telefonica.service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @GetMapping
    public String listarContactos(Model model) {
        // Verifica si ya existe el objeto contacto (puede venir de un redirect con error)
        if (!model.containsAttribute("contacto")) {
            model.addAttribute("contacto", new Contacto());
        }
        model.addAttribute("contactos", contactoService.obtenerTodosLosContactos());
        model.addAttribute("totalContactos", contactoService.contarContactos());
        return "index";
    }

    @PostMapping("/agregar")
    public String agregarContacto(@ModelAttribute("contacto") Contacto contacto,
                                  RedirectAttributes redirectAttributes) {
        try {
            contactoService.agregarContacto(contacto);
            redirectAttributes.addFlashAttribute("mensaje", "Contacto agregado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
            // Mantener los datos del contacto en caso de error
            redirectAttributes.addFlashAttribute("contacto", contacto);
        }
        return "redirect:/";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarContacto(@PathVariable Long id,
                                   RedirectAttributes redirectAttributes) {
        if (contactoService.eliminarContacto(id)) {
            redirectAttributes.addFlashAttribute("mensaje", "Contacto eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } else {
            redirectAttributes.addFlashAttribute("mensaje", "No se pudo eliminar el contacto");
            redirectAttributes.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/";
    }
}