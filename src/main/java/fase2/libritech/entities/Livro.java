package fase2.libritech.entities;

import fase2.libritech.entities.enums.StatusLivro;

public class Livro {
	 private int id;
	    private String titulo;
	    private String autor;
	    private String isbn;
	    private double precoCusto;
	    private int estoque;
	    private String status;

	    public Livro() {
	    }

	    public Livro(String titulo, String autor, String isbn, double precoCusto, int estoque, String status) {

	        this.titulo=titulo;
	        this.autor=autor;
	        this.isbn=isbn;
	        this.precoCusto=precoCusto;
	        this.estoque=estoque;
	        this.status=status;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {

	        if(id <= 0) {
	            throw new IllegalArgumentException( "ID inválido.");
	        }

	        this.id = id;
	    }

	    public String getTitulo() {
	        return titulo;
	    }

	    public void setTitulo(String titulo) {

	        if(titulo == null || titulo.isBlank()) {
	            throw new IllegalArgumentException( "Título é obrigatório.");
	        }

	        this.titulo = titulo;
	    }

	    public String getAutor() {
	        return autor;
	    }

	    public void setAutor(String autor) {

	        if(autor == null || autor.isBlank()) {
	            throw new IllegalArgumentException("Autor é obrigatório.");
	        }

	        this.autor = autor;
	    }

	    public String getIsbn() {
	        return isbn;
	    }

	    public void setIsbn(String isbn) {

	        if(isbn == null || isbn.isBlank()) {
	            throw new IllegalArgumentException("ISBN é obrigatório.");
	        }

	        this.isbn = isbn;
	    }

	    public double getPrecoCusto() {
	        return precoCusto;
	    }

	    public void setPrecoCusto(double precoCusto) {

	        if(precoCusto < 0) {
	            throw new IllegalArgumentException("Preço não pode ser negativo.");
	        }

	        this.precoCusto = precoCusto;
	    }

	    public int getEstoque() {
	        return estoque;
	    }

	    public void setEstoque(int estoque) {

	        if(estoque < 0) {
	            throw new IllegalArgumentException("Estoque não pode ser negativo.");
	        }

	        this.estoque = estoque;
	    }

	    public String getStatus() {
	        return status;
	    }
	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public void setStatus(StatusLivro status) {

	        this.status = status.name();;
	    }
}
