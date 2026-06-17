import javax.swing.JOptionPane;

public class Eventos {

    private int codigoEvento;
    private String nomeEvento;
    private String local;
    private double valorIns;
    private int vagasDisp;
    private int cargaH;

    public Eventos(int codigoEvento, String nomeEvento, String local, double valorIns, int vagasDisp, int cargaH) {
        this.codigoEvento = codigoEvento;
        this.nomeEvento = nomeEvento;
        this.local = local;
        this.valorIns = valorIns;
        this.vagasDisp = vagasDisp;
        this.cargaH = cargaH;
    }

    public void exibirInformacoes() {
        System.out.println("Código do evento: " + codigoEvento);
        System.out.println("Evento: " + nomeEvento);
        System.out.println("Localização: " + local);
        System.out.println("Valor inscrição: " + valorIns);
        System.out.println("Quantidade de vagas disponíveis: " + vagasDisp);
        System.out.println("Carga horária: " + cargaH);
    }

    public void situacaoVagas() {
        if (vagasDisp <= 0) {
            System.out.println("Não há vagas.");
        } else {
            System.out.println("Há vagas.");
        }
    }

    public void quantidadeVagas() {
        if (vagasDisp < 10) {
            System.out.println("Últimas vagas");
        } else if (vagasDisp <= 30) {
            System.out.println("Vagas moderadas");
        } else {
            System.out.println("Há muitas vagas disponíveis");
        }
    }

    public void Desconto() {
        if (valorIns > 300) {
            int valorComDesconto = (int) (valorIns * 0.90);
            System.out.println("Você tem direito a 10% de desconto no valor da inscrição.");
            System.out.println("Valor com desconto: " + valorComDesconto+" reais");
        } else {
            System.out.println("Não há desconto para inscrições abaixo ou iguais a R$ 300,00.");
        }
    }

    public void alerta() {
    if (vagasDisp < 10) {
        JOptionPane.showMessageDialog(
            null,
            "Atenção! o evento: "+ nomeEvento  + " está com as ultimas vagas disponívei");
    } 
}}
