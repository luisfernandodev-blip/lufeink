package com.luis.lufeink.controller;

import com.luis.lufeink.model.Quadro;
import com.luis.lufeink.service.QuadroService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/quadros")
public class QuadroController {

    private final QuadroService quadroService;

    public QuadroController(QuadroService quadroService) {
        this.quadroService = quadroService;
    }

    @GetMapping
    public List<Quadro> listar() {
        return quadroService.listar();
    }

    @PostMapping
    public void criarQuadro(@RequestBody Quadro quadro) {
        quadroService.adicionar(quadro);
    }
}
