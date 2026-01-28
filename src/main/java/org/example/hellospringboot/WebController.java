package org.example.hellospringboot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;

@Controller
@RequestMapping("/")
class WebController {

    VideojuegoRepository videojuegoRepository;

    public WebController(VideojuegoRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }

   @GetMapping("/")
   public String index(@RequestParam(required = false) String plataforma, Model model) {

       List<Videojuego> videojuegos;
       String plataformaSeleccionada;

       if (plataforma != null && !plataforma.isEmpty() && !"Todas".equalsIgnoreCase(plataforma)) {
           videojuegos = videojuegoRepository.findByPlataformaContainingIgnoreCase(plataforma);
           plataformaSeleccionada = plataforma;
       } else {
           videojuegos = videojuegoRepository.findAll();
           plataformaSeleccionada = "Todas";
       }

       model.addAttribute("videojuegos", videojuegos);
       model.addAttribute("plataformaSeleccionada", plataformaSeleccionada);
       model.addAttribute("plataformas", buildPlataformasUnicas());

       return "index";
   }

    @GetMapping("/videojuego/{id}")
    public String getVideojuego(@PathVariable Integer id, Model model) {
        if (videojuegoRepository.findById(id).isPresent()) {
            Videojuego videojuego = videojuegoRepository.findById(id).get();
            model.addAttribute("videojuego", videojuego);
            model.addAttribute("plataformas", buildPlataformasUnicas());
            model.addAttribute("plataformaSeleccionada", "Todas");
            return "videojuego";
        } else {
            model.addAttribute("error", "El videojuego con id " + id + " no existe.");
            return "error";
        }
    }

    private List<String> buildPlataformasUnicas() {
        List<String> plataformasCrudas = videojuegoRepository.findAllPlataformas();
        Set<String> plataformasSet = new TreeSet<>();
        for (String valor : plataformasCrudas) {
            if (valor == null || valor.isBlank()) continue;
            String[] parts = valor.split(",");
            for (String p : parts) {
                String trimmed = p.trim();
                if (trimmed.isEmpty()) continue;
                String lower = trimmed.toLowerCase();
                String normalizada;
                if (lower.contains("playstation")) normalizada = "PlayStation";
                else if (lower.contains("xbox")) normalizada = "Xbox";
                else if (lower.contains("nintendo switch")) normalizada = "Nintendo Switch";
                else if (lower.equals("pc")) normalizada = "PC";
                else normalizada = trimmed;
                plataformasSet.add(normalizada);
            }
        }
        return new ArrayList<>(plataformasSet);
    }

}
