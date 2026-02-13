import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ContadorVisitas {
    public static void main(String[] args) {
        HashMap<String, Integer> visitas = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        String pagina;

        System.out.println("Introduce nombres de páginas (escribe 'fin' para terminar):");

        while (true) {
            pagina = scanner.nextLine();

            if (pagina.equals("fin")) {
                break;
            }

            if (visitas.containsKey(pagina)) {
                visitas.put(pagina, visitas.get(pagina) + 1);
            } else {
                visitas.put(pagina, 1);
            }
        }

        System.out.println("\nNúmero de visitas por página:");
        for (Map.Entry<String, Integer> entry : visitas.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        scanner.close();
    }
}
