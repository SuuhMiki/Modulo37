package com.exemplo.model;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Classe modelo usando Lombok para reduzir código boilerplate
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pessoa {
    private String nome;
    private int idade;
    private String email;
    private String cidade;

    /**
     * Verifica se a pessoa é maior de idade
     */
    public boolean isMaiorDeIdade() {
        return idade >= 18;
    }
}
