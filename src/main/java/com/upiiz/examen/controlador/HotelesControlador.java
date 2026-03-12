package com.upiiz.examen.controlador;

import com.upiiz.examen.modelo.Hoteles;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/Hoteles")
public class HotelesControlador {

    private static List<Hoteles> listaHoteles = new ArrayList<>();
    private static int contadorId = 11;

    static {
        listaHoteles.add(new Hoteles(1, "Hotel Real", "Zacatecas", 5, "4921002030"));
        listaHoteles.add(new Hoteles(2, "Posada del Sol", "Jerez", 4, "4941052030"));
        listaHoteles.add(new Hoteles(3, "Hacienda San Gil", "Fresnillo", 5, "4931082030"));
        listaHoteles.add(new Hoteles(4, "Hotel Centro", "Zacatecas", 3, "4921056030"));
        listaHoteles.add(new Hoteles(5, "Quinta Real", "Zacatecas", 5, "4921072030"));
        listaHoteles.add(new Hoteles(6, "Hotel Avenida", "Guadalupe", 3, "4921092030"));
        listaHoteles.add(new Hoteles(7, "Parador Zacatecas", "Zacatecas", 4, "4921102030"));
        listaHoteles.add(new Hoteles(8, "Hotel Alameda", "Jerez", 3, "4941122030"));
        listaHoteles.add(new Hoteles(9, "Spa Hacienda", "Sombrerete", 4, "4951152030"));
        listaHoteles.add(new Hoteles(10, "Eco Hotel", "Monte Escobedo", 4, "4971182030"));
    }

    @GetMapping
    public String listarHoteles(Model model) {
        model.addAttribute("hoteles", listaHoteles);
        return "lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("hotel", new Hoteles());
        return "crear";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Hoteles hotel) {
        hotel.setId(contadorId++);
        listaHoteles.add(hotel);
        return "redirect:/Hoteles";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable int id, Model model) {
        Hoteles hotel = listaHoteles.stream().filter(h -> h.getId() == id).findFirst().orElse(null);
        model.addAttribute("hotel", hotel);
        return "editar";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable int id, @ModelAttribute Hoteles hotelActualizado) {
        for (int i = 0; i < listaHoteles.size(); i++) {
            if (listaHoteles.get(i).getId() == id) {
                hotelActualizado.setId(id);
                listaHoteles.set(i, hotelActualizado);
                break;
            }
        }
        return "redirect:/Hoteles";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable int id, Model model) {
        Hoteles hotel = listaHoteles.stream().filter(h -> h.getId() == id).findFirst().orElse(null);
        model.addAttribute("hotel", hotel);
        return "eliminar";
    }

    @PostMapping("/borrar/{id}")
    public String eliminar(@PathVariable int id) {
        listaHoteles.removeIf(h -> h.getId() == id);
        return "redirect:/Hoteles";
    }
}