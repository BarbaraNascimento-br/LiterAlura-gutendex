package br.com.alura.literAlura.LiterAlura.repository;

import br.com.alura.literAlura.LiterAlura.model.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

    @Query("SELECT b FROM BookEntity b")
    List<BookEntity> listarLivrosJPQL();

    @Query("""
            SELECT b 
            FROM BookEntity b ORDER BY b.nomeDoAutor
            """)
    List<BookEntity> listarAutoresJPQL();

    @Query("SELECT b FROM BookEntity b WHERE b.nomeDoAutor = :nome")
    List<BookEntity> buscarLivrosPorAutorJPQL(String nome);

    @Query("""
            SELECT b.nomeDoAutor 
            FROM BookEntity b
            WHERE b.nascimentoDoAutor <= :ano
             AND (b.falecimentoDoAutor IS NULL OR b.falecimentoDoAutor >= :ano)
            GROUP BY b.nomeDoAutor
             """)
    List<String> buscarAutorVivoNoAnoJPQL(@Param("ano") int ano);

    @Query("""
            SELECT b.titulo
            FROM BookEntity b
            WHERE b.language = :idioma""")
    List<String> listarLivrosPorIdiomaJPQL(@Param("idioma") String idioma);
}
