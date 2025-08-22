import java.util.Arrays;
import java.util.Scanner;

public class Candidatos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el número de candidatos");
        int candidatos = sc.nextInt();

        System.out.println("Ingresa el número de votantes");
        int votantes = sc.nextInt();

        int[] votos = new int[votantes];

        for (int i = 0; i < votantes; i++) {
            System.out.println("Por que candidato votas?");
            int voto = sc.nextInt();
            if (voto > candidatos){
                System.out.println("Ese candidato no exite!");
                i--;
            }
            else {
                votos[i] = voto;
            }
        }

        int[] votoOrdenado = Arrays.stream(votos).sorted().toArray();

        int valorMax = 0;
        int repe = 0;
        int cont = 0;

        for (int i = 0; i < votoOrdenado.length - 1; i++) {
            if (votoOrdenado[i] == votoOrdenado[i+1]){
                cont++;
            }
            else { cont = 0; }

            if (cont > repe){
                repe = cont;
                valorMax = votoOrdenado[i];
            }
        }
        if (valorMax == 0){
            System.out.println("Empate");
        } else {
            System.out.println("Gana el candidato: " + valorMax);
        }
    }
}
