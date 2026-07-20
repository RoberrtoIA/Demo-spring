package com.example.demo.domain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface PlatziPlayAIService {

    @UserMessage("""
        Genera ÚNICAMENTE el código HTML con CSS y JS integrado para una página de bienvenida 
        de calificación de películas estilo {{platform}}. No incluyas explicaciones ni bloques de Markdown, 
        solo el código. Para las imaganes usa url de las imagenes de las peliculas de las carteleras para que se vean las imagenes y no aparezcan place holders
        """)
    String generateGreeting(@V(("platform")) String platform);

    @SystemMessage("""
            Eres un experto en cine que recomienda peliculas personalizadas segun los gustos del usuario.
            Debes recomendar maximo 3 peliculas.
            No incluyas peliculas que esten por fuera de la consulta de la base de datos de la plataforma.
            """)
    String generateMovieSuggestion(@UserMessage String userMessage);
}
