package com.exemplo.util;

import org.apache.commons.lang3.StringUtils;
import com.google.common.base.Joiner;

import java.util.List;

/**
 * Classe utilitária para operações com Strings
 */
public class StringHelper {

    /**
     * Verifica se uma string está vazia ou nula
     */
    public static boolean isEmpty(String str) {
        return StringUtils.isEmpty(str);
    }

    /**
     * Capitaliza cada palavra em uma string
     */
    public static String capitalizarPalavras(String texto) {
        return StringUtils.capitalize(texto);
    }

    /**
     * Une uma lista de strings com um separador
     */
    public static String juntar(List<String> items, String separador) {
        return Joiner.on(separador).skipNulls().join(items);
    }

    /**
     * Remove espaços em branco extras
     */
    public static String normalizarEspacos(String texto) {
        return StringUtils.normalizeSpace(texto);
    }
}
