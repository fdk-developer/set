import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Set<Usuario> usuarios = new HashSet<>();
        usuarios.add(new Usuario(1, "Francisco"));
        usuarios.add(new Usuario(2, "Maria"));
        usuarios.add(new Usuario(1, "João"));
        usuarios.add(new Usuario(2, "Pedro"));
        usuarios.add(new Usuario(2, "Pedro"));      // nao vai adicionar duplicado


        // se nao tiver definido o equal e hash na classe Usuario ele não irá conseguir encontrar o valor
        System.out.println( usuarios.contains(new Usuario(1, "Francisco")) );

        usuarios.forEach(System.out::println);

        System.out.println("----------------------------------------");

        var iterator = usuarios.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }



    }
}