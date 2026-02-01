package br.com.alura.literAlura.LiterAlura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Biblioteca")
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(name = "nome_autor")
    private String nomeDoAutor;

    @Column(name = "nascimento_autor")
    private Integer nascimentoDoAutor;

    @Column(name = "falecimento_autor")
    private Integer falecimentoDoAutor;

    @Column(name = "numero_download")
    private Integer downloands;

    @Column(name = "language")
    private String language;


    public BookEntity() {}



    // get e set

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getDownloands() {
        return downloands;
    }

    public void setDownloands(Integer downloands) {
        this.downloands = downloands;
    }

    public Integer getFalecimentoDoAutor() {
        return falecimentoDoAutor;
    }

    public void setFalecimentoDoAutor(Integer falecimentoDoAutor) {
        this.falecimentoDoAutor = falecimentoDoAutor;
    }

    public Integer getNascimentoDoAutor() {
        return nascimentoDoAutor;
    }

    public void setNascimentoDoAutor(Integer nascimentoDoAutor) {
        this.nascimentoDoAutor = nascimentoDoAutor;
    }

    public String getNomeDoAutor() {
        return nomeDoAutor;
    }

    public void setNomeDoAutor(String nomeDoAutor) {
        this.nomeDoAutor = nomeDoAutor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
