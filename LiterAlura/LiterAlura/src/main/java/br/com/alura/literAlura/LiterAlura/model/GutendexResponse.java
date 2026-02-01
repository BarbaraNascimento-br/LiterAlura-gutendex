package br.com.alura.literAlura.LiterAlura.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    private  int count;
    private List<Book> results;

    public GutendexResponse() {
    }

    public List<Book> getResults() {
        return results;
    }

    public int getCount() {
        return count;
    }
}
