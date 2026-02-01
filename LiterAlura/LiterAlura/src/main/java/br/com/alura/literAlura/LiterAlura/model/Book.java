package br.com.alura.literAlura.LiterAlura.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Book {
    private int id;
    private String title;
    private List<Author> authors;
    private List<String> languages;
    @JsonProperty("download_count")
    private Integer downloadCcount;


    public Book() {
    }

    public Book(int id, String title, List<Author> authors, List<String> languages, Integer downloadCcount) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.languages = languages;
        this.downloadCcount = downloadCcount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public Integer getDownloadCcount() {
        return downloadCcount;
    }

    public void setDownloadCcount(Integer downloadCcount) {
        this.downloadCcount = downloadCcount;
    }

    @Override
    public String toString() {
        return "Título='" + title + '\'' +
                ", Autor=" + authors +
                ", Ídiomas=" + languages +
                ", downloads=" + downloadCcount +
                ", id=" + id ;
    }
}
