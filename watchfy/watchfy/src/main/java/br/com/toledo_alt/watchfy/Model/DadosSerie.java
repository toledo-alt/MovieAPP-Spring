package br.com.toledo_alt.watchfy.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public record DadosSerie(@JsonAlias("Title") String title, @JsonAlias("totalSeasons") Integer seasons,@JsonAlias("imdbRating") String rate) {
}
