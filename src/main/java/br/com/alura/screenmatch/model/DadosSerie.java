package br.com.alura.screenmatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import tools.jackson.databind.node.StringNode;

public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}
