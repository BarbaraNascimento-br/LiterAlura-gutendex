package br.com.alura.literAlura.LiterAlura.principal;

import br.com.alura.literAlura.LiterAlura.model.BookEntity;
import br.com.alura.literAlura.LiterAlura.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Component
public class Main {

    @Autowired
    private BookService bookService;


    public void exibirMain(){

        Scanner leitura = new Scanner(System.in);
        var opcao = -1;

        while (opcao != 0) {
            System.out.println("""
                    
                    ===== MENU ======
                    1 - Buscar livro pelo o título 
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros em um determinado idioma
                    0 - Sair
                    =================
                    """);

            System.out.print("Escolha uma opção: ");
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    dadosDoLivro(leitura);
                    break;
                case 2:
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutorPorAno(leitura);
                    break;
                case 5:
                    listarLivrosPorDeterminadoIdioma(leitura);
                    break;
                case 0:
                    System.out.println("saindo...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void listarLivrosPorDeterminadoIdioma(Scanner leitura) {
        System.out.println("""
                ================
                en - Inglês
                pt - Português
                fn - Francês
                es - Espanhol
                ================
                Escolha um idioma:
                (Digite apenas a sigla do idioma desejado)""");
        String idioma = leitura.nextLine();

        List<String> litrosIdiomas = bookService.listarLivrosPorIdioma(idioma);
        System.out.println("Livros como o idioma " + idioma);
        litrosIdiomas.forEach(i -> System.out.println("-" + i));

    }

    private void listarAutorPorAno(Scanner leitura) {
        System.out.println("Insira o ano que desaja pesquisar:");
        int ano = leitura.nextInt();

        List<String> autoresVivos = bookService.listarLivrosComAutorVivoNoAno(ano);
        System.out.println("Auto(es) vivo(s) no ano " + ano + ":");
        autoresVivos.forEach(autor -> System.out.println("-" + autor));


    }

    private void listarAutoresRegistrados() {
        List<BookEntity> autores = bookService.listarAutores();

        if(autores.isEmpty()){
            System.out.println("Autor não Registrado");
            return;
        }

        Map<String, List<BookEntity>> autoresMap = autores.stream()
                .collect(Collectors.groupingBy(BookEntity::getNomeDoAutor));

        System.out.println("AUTORES REGISTRADOS");

        autoresMap.forEach((nomeAutor, livrosDoAutor) -> {

            BookEntity ref = livrosDoAutor.get(0);
            System.out.printf("""
                    Autor: %s
                    Ano de Nascimento: %s
                    Ano de Falecimento: %s
                    """.formatted(ref.getNomeDoAutor(),ref.getNascimentoDoAutor(),ref.getFalecimentoDoAutor()));
            System.out.println("Livro(s): ");
            livrosDoAutor.forEach(l -> System.out.println("-" + l.getTitulo()));
            System.out.println("----------------------------");

        } );


    }

    private void listarLivrosRegistrados() {
        var livros = bookService.listarLivros();

        if(livros.isEmpty()){
            System.out.println("Nenhum livro registrado.");
            return;
        }

        livros.forEach(livro -> System.out.println("""
                ----------------------------
                Título: %s
                Autor: %s
                Idioma: %s
                Número de downloads: %s
                ----------------------------
              """.formatted(
                      livro.getTitulo(),livro.getNomeDoAutor(),livro.getLanguage(),livro.getDownloands()
        )));
    }

    private void dadosDoLivro(Scanner leitura) {
        System.out.println("Digite um livre que procura:");
        String termo = leitura.nextLine();

        bookService.pesquisarLivro(termo);


    }
}
