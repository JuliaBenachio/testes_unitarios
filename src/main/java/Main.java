import java.util.*;
import java.util.stream.*;

class Pessoa {
    String nome;
    String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return nome + " - " + sexo;
    }
}

public class Main {

    public static List<Pessoa> filtrarMulheres(List<Pessoa> listaPessoas) {
        return listaPessoas.stream()
                .filter(p -> p.sexo.equalsIgnoreCase("F"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite pessoas no formato: nome,sexo (ex: Maria,F)");
        System.out.println("Digite 'fim' para encerrar");

        List<Pessoa> listaPessoas = new ArrayList<>();

        while (true) {
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }

            String[] partes = entrada.split(",");

            if (partes.length == 2) {
                String nome = partes[0].trim();
                String sexo = partes[1].trim();

                listaPessoas.add(new Pessoa(nome, sexo));
            } else {
                System.out.println("Formato inválido! Use nome,sexo");
            }
        }

        List<Pessoa> mulheres = filtrarMulheres(listaPessoas);

        System.out.println("\nLista de mulheres:");
        mulheres.forEach(System.out::println);
    }
}