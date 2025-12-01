package com.exemplo;

import org.apache.commons.lang3.StringUtils;
import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe principal demonstrando o uso de várias bibliotecas
 */
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Iniciando aplicação Maven com bibliotecas Java");

        // Exemplo usando Apache Commons Lang
        String texto = "  hello world  ";
        String textoCapitalizado = StringUtils.capitalize(texto.trim());
        logger.info("Texto capitalizado: {}", textoCapitalizado);

        // Exemplo usando Gson para JSON
        Map<String, Object> dados = new HashMap<>();
        dados.put("nome", "João");
        dados.put("idade", 30);
        dados.put("cidade", "São Paulo");

        Gson gson = new Gson();
        String json = gson.toJson(dados);
        logger.info("JSON gerado: {}", json);

        // Convertendo JSON de volta para objeto
        @SuppressWarnings("unchecked")
        Map<String, Object> dadosDesserializados = gson.fromJson(json, Map.class);
        logger.info("Dados desserializados: {}", dadosDesserializados);

        logger.info("Aplicação finalizada com sucesso!");
    }
}
