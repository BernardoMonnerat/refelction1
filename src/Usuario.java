import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private Integer idade;


    private static List<Object> minhaLista = new ArrayList<>();

    public Usuario() {}

    public Usuario(String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void adicionarALista(Object obj) {
        minhaLista.add(obj);
    }

    public List<Object> getMinhaLista() {
        return minhaLista;
    }

    @Override
    public String toString() {
        return "Usuario{nome='" + nome + "', idade=" + idade + "}";
    }


}
