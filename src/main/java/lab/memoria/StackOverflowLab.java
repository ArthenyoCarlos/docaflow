package lab.memoria;

public class StackOverflowLab {

    private static int profundidade;

    public static void main(String[] args) {
        try {
            posicaoNaFila(1);
        } catch (StackOverflowError erro) {
            System.out.println("Profundidade registrada: " + profundidade);
        }
    }

    private static void posicaoNaFila(int n) {
        profundidade = n;
        posicaoNaFila(n + 1);
    }
}
