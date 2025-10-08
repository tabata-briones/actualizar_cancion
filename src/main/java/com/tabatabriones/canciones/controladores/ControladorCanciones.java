package com.tabatabriones.canciones.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.tabatabriones.canciones.modelos.Cancion;
import com.tabatabriones.canciones.servicios.ServicioCanciones;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;






@Controller
public class ControladorCanciones {

    @Autowired
    private final ServicioCanciones servicioCanciones;

    public ControladorCanciones(ServicioCanciones servicioCanciones){
        this.servicioCanciones = servicioCanciones;
    }

    @GetMapping("/canciones")
    public String canciones(Model model){
        List<Cancion>listaCanciones = this.servicioCanciones.obtenerTodos();
        model.addAttribute("listaCanciones", listaCanciones);
        return "canciones";
    }

    @GetMapping("/canciones/detalle/{id}")
    public String detalleCancion(@PathVariable Long id, Model model) {
    Cancion cancion = servicioCanciones.obtenerCancion(id);
    model.addAttribute("cancion", cancion);
    return "detalleCancion";
    }

    @GetMapping("/canciones/formulario/agregar")
    public String formularioAgregarCancion(Model model) {
        model.addAttribute("cancion", new Cancion());
        return "agregarCancion";
    }
    
    @PostMapping("/canciones/procesa/agregar")
    public String procesaAgregarCancion(@Valid @ModelAttribute("cancion") Cancion cancion,
                                        BindingResult bindingResult) {
        
        if(bindingResult.hasErrors()){
            return "agregarCancion";
        }
        servicioCanciones.agregarCancion(cancion);
        return "redirect:/canciones";
    }
    
    @GetMapping("/canciones/formulario/editar/{idCancion}")
    public String formularioEditarCancion(@PathVariable Long idCancion,
                                            Model model){
        Cancion cancion = this.servicioCanciones.obtenerCancion(idCancion);
        model.addAttribute("cancion", cancion);
        return"editarCancion";
    }

    @PutMapping("/canciones/procesa/editar/{idCancion}")
    public String actualizaCancion(@Valid @ModelAttribute("cancion") Cancion cancion,
                                    BindingResult validaciones,
                                    @PathVariable Long idCancion){
        if(validaciones.hasErrors()){
            return "editarCancion";
        }

    cancion.setId(idCancion);
    this.servicioCanciones.actualizaCancion(cancion);
        return "redirect:/canciones/detalle/" + idCancion;
    }
}