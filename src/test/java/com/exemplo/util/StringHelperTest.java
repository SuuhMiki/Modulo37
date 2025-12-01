package com.exemplo.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para a classe StringHelper
 */
class StringHelperTest {

    @Test
    @DisplayName("Deve verificar se string está vazia")
    void deveVerificarStringVazia() {
        assertTrue(StringHelper.isEmpty(null));
        assertTrue(StringHelper.isEmpty(""));
        assertFalse(StringHelper.isEmpty("texto"));
    }

    @Test
    @DisplayName("Deve capitalizar palavras")
    void deveCapitalizarPalavras() {
        String resultado = StringHelper.capitalizarPalavras("hello world");
        assertEquals("Hello world", resultado);
    }

    @Test
    @DisplayName("Deve juntar strings com separador")
    void deveJuntarStrings() {
        List<String> items = Arrays.asList("maçã", "banana", "laranja");
        String resultado = StringHelper.juntar(items, ", ");
        assertEquals("maçã, banana, laranja", resultado);
    }

    @Test
    @DisplayName("Deve normalizar espaços")
    void deveNormalizarEspacos() {
        String resultado = StringHelper.normalizarEspacos("  muito   espaço   aqui  ");
        assertEquals("muito espaço aqui", resultado);
    }
}
