package br.com.alura.literAlura.LiterAlura.service;

import br.com.alura.literAlura.LiterAlura.client.GutendexClient;
import br.com.alura.literAlura.LiterAlura.model.Author;
import br.com.alura.literAlura.LiterAlura.model.Book;
import br.com.alura.literAlura.LiterAlura.model.BookEntity;
import br.com.alura.literAlura.LiterAlura.model.GutendexResponse;
import br.com.alura.literAlura.LiterAlura.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final GutendexClient client;
    private final ObjectMapper mapper;
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
        this.client = new GutendexClient();
        this.mapper = new ObjectMapper();
    }


    private BookEntity converterParaEntity(Book book){
        BookEntity entity = new BookEntity();

        entity.setTitulo(book.getTitle());

        if (book.getAuthors() != null && !book.getAuthors().isEmpty()){
            entity.setNomeDoAutor(book.getAuthors().get(0).getName());
            entity.setFalecimentoDoAutor(book.getAuthors().get(0).getAnoDaFalecimento());
            entity.setNascimentoDoAutor(book.getAuthors().get(0).getAnoDeNascimento());
        }

        if (book.getLanguages() != null && !book.getLanguages().isEmpty()){
            entity.setLanguage(book.getLanguages().get(0));
        }

        entity.setDownloands(book.getDownloadCcount());

        return entity;
    }

    public void pesquisarLivro(String termo) throws RuntimeException {
        try{
            String json = client.buscarLivro(termo);
            GutendexResponse resposta = mapper.readValue(json, GutendexResponse.class);

            List<Book> livros = resposta.getResults();

            if(livros.isEmpty() || livros == null){
                System.out.println("Livro não encontrado");
                return;
            }
            Book bookApi = livros.get(0);
            BookEntity entity = converterParaEntity(bookApi);
            repository.save(entity);

            System.out.println("--------------------");
            System.out.println("Título: " + bookApi.getTitle());
            System.out.println("Autor: " + bookApi.getAuthors().get(0).getName());
            System.out.println("Idioma: " + bookApi.getLanguages());
            System.out.println("Número de Download: " + bookApi.getDownloadCcount());
            System.out.println("--------------------");


        }catch (Exception e){
            throw new RuntimeException("Erro ao processar Json", e);
        }
    }
    public List<BookEntity> listarLivros(){
        return repository.listarLivrosJPQL();
    }
    public  List<BookEntity> listarAutores(){
        return repository.listarAutoresJPQL();
    }
    public List<String> listarLivrosComAutorVivoNoAno(int ano){
        return repository.buscarAutorVivoNoAnoJPQL(ano);
    }
    public List<String>listarLivrosPorIdioma(String idioma){
        return repository.listarLivrosPorIdiomaJPQL(idioma);
    }
}
