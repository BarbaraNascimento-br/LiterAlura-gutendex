package br.com.alura.literAlura.LiterAlura.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Author {
    private String name;
    @JsonProperty("birth_year")
    private Integer anoDeNascimento;
    @JsonProperty("death_year")
    private Integer anoDaFalecimento;

    public Author() {}

    public Author(String name, Integer anoDeNascimento, Integer anoDaFalecimento) {
        this.name = name;
        this.anoDeNascimento = anoDeNascimento;
        this.anoDaFalecimento = anoDaFalecimento;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAnoDeNascimento() {
        return anoDeNascimento;
    }

    public void setAnoDeNascimento(Integer anoDeNascimento) {
        this.anoDeNascimento = anoDeNascimento;
    }

    public Integer getAnoDaFalecimento() {
        return anoDaFalecimento;
    }

    public void setAnoDaFalecimento(Integer anoDaFalecimento) {
        this.anoDaFalecimento = anoDaFalecimento;
    }

    @Override
    public String toString() {
        return "Nome do Autor:" + name + " " +
                "Ano de Nascimento: " + anoDeNascimento + " " +
                "Ano do Falecimento: " + anoDaFalecimento;
    }
}
