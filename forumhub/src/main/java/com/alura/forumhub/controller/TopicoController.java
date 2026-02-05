package com.alura.forumhub.controller;

import com.alura.forumhub.domain.topico.DatosRegistroTopico;
import com.alura.forumhub.domain.topico.Topico;
import com.alura.forumhub.domain.topico.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    // RUTA POST: Para registrar nuevos tópicos
    @PostMapping
    public void registrarTopico(@RequestBody @Valid DatosRegistroTopico datosRegistroTopico) {
        Topico topico = new Topico(datosRegistroTopico);
        topicoRepository.save(topico);
        System.out.println("Tópico recibido y guardado: " + topico.getTitulo());
    }

    // RUTA GET: Para ver la lista de tópicos
    @GetMapping
    public List<Topico> listadoTopicos() {
        return topicoRepository.findAll();
    }
}