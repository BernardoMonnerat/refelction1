import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private String nome;
    private Integer idade;

    private static List<Usuario> minhaLista = new ArrayList<>();

    public Usuario(){}

    public Usuario(String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void adicionarALista(Usuario obj) {
        minhaLista.add(obj);
        System.out.println("Objeto adicionado à lista interna de " + this.nome);
    }
    public List<Usuario> getMinhaLista() {
        return minhaLista;
    }

    @Override
    public String toString() {
        return "Usuario{nome='" + nome + "', idade=" + idade + "}";
    }

}
