
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Eventos> Listaevento = new ArrayList<>();

        System.out.println("Preencha as informações abaixo");
        for (int e = 1; e <= 3; e++) {
            System.out.println("\nEVENTO " + e );
            System.out.print("Código do Evento: ");
            int codigoEvento = entrada.nextInt();
            entrada.nextLine();

            System.out.print("Nome do evento: ");
            String nomeEvento = entrada.nextLine();

            System.out.print("Local: ");
            String local = entrada.nextLine();

            System.out.print("Valor da inscrição: ");
            double valorIns = entrada.nextDouble();
            entrada.nextLine();

            System.out.print("Quantidade de vagas disponíveis: ");
            int vagasDisp = entrada.nextInt();
            entrada.nextLine();

            System.out.print("Carga Horária: ");
            int cargaH = entrada.nextInt();
            entrada.nextLine();

            Eventos evento = new Eventos(codigoEvento, nomeEvento, local, valorIns, vagasDisp, cargaH);
            Listaevento.add(evento);
        }

        System.out.println("\n=== Todos os eventos cadastrados ===");
        int index = 1;
        for (Eventos e : Listaevento) {
            System.out.println("--- Evento: " + index);
            e.situacaoVagas();
            e.exibirInformacoes();
            e.quantidadeVagas();
            e.Desconto();
            System.out.println();
            e.alerta();
            index++;
            System.out.println();
        }

        entrada.close();
    }
}
