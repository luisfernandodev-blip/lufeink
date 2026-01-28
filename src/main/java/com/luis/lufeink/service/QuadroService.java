package com.luis.lufeink.service;

import com.luis.lufeink.model.Quadro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuadroService {

    private final List<Quadro> quadros = new ArrayList<>();

    public Quadro adicionar(Quadro quadro) {
        quadros.add(quadro);
        return quadro;
    }

    public List<Quadro> listar() {
        return quadros;
    }
}

