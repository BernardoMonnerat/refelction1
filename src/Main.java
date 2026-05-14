
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int escolha = 0;


        Object novoUsuario = null;


        while (escolha != 2) {
            System.out.println("\n1 - Adicionar novo usuário");
            System.out.println("2 - Encerrar programa");
            System.out.println("3 - Listar usuários");
            System.out.print("Escolha: ");

            escolha = sc.nextInt();
            sc.nextLine();

            switch (escolha) {
                case 1:
                    System.out.println("Digite o nome do novo usuario: ");
                    String nome = sc.nextLine();

                    System.out.println("Digite a idade do novo usuario:  ");
                    Integer idade = sc.nextInt();
                    sc.nextLine();

                    novoUsuario = instanciarUsuario(Usuario.class, nome, idade);


                    chamarMetodo(novoUsuario, "adicionarALista", novoUsuario);
                    break;

                case 3:
                    if (novoUsuario != null) {
                        System.out.println("Usuário atual: " + novoUsuario);
                        chamarMetodo(novoUsuario, "getMinhaLista");
                    } else {
                        System.out.println("Nenhum usuário criado ainda.");
                    }
                    break;

                case 2:
                    System.out.println("Programa encerrado!");
                    break;
            }
        }



    }

      public static<o> o instanciarUsuario(Class clazz, Object... parametros) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<?>[] tipoVariavel = new Class[parametros.length];
          for (int i = 0; i < parametros.length; i++) {
              tipoVariavel[i] = parametros[i].getClass();
          }

          Constructor<o> constructor = clazz.getConstructor(tipoVariavel);

          return constructor.newInstance(parametros);
      }

      public static Object chamarMetodo(Object obj, String nome, Object... parametros) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

          Class<?>[] tiposVariaveis = new Class[parametros.length];
          for (int i = 0; i < parametros.length; i++) {
              tiposVariaveis[i] = parametros[i].getClass();
          }
          Method m = obj.getClass().getDeclaredMethod(nome, tiposVariaveis);
          m.setAccessible(true);
         return m.invoke(obj, parametros);
      }

}
