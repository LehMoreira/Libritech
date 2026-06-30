package fase2.libritech.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Emprestimo {

    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDateTime dataSaida;
    private LocalDate dataPrevista;
    private LocalDateTime dataDevolucao;

    public Emprestimo() {
    }

    public Emprestimo(
            Usuario usuario,
            Livro livro) {

        this.usuario = usuario;
        this.livro = livro;

        this.dataSaida = LocalDateTime.now();

        this.dataPrevista =
                LocalDate.now().plusDays(
                        usuario.getDiasPrazoEmprestimo());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public void setDataPrevista(LocalDate dataPrevista) {
        this.dataPrevista = dataPrevista;
    }

    public LocalDateTime getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDateTime dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}