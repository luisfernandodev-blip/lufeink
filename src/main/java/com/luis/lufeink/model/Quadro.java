package com.luis.lufeink.model;

import java.math.BigDecimal;

public class Quadro {
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }


    private String titulo;
    private String descricao;
    private BigDecimal preco;
    private boolean disponivel;
}

