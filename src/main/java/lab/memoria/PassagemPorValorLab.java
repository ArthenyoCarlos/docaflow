package lab.memoria;

import java.time.LocalDateTime;

public class PassagemPorValorLab {

    public static void main(String[] args) {
        Agendamento a = new Agendamento("Transportadora X", 5, LocalDateTime.of(2026, 12, 7, 10, 0));
        System.out.println("Antes da remarcação: " + a);
        remarcar(a, LocalDateTime.of(2026, 12, 7, 11, 0));
        System.out.println("Depois da remarcação: " + a);

        System.out.println("Antes da troca: " + a);
        trocar(a);
        System.out.println("Depois da troca: " + a);

        int totalAgendamentos = 1;
        System.out.println("Antes do incremento: " + totalAgendamentos);
        incrementar(totalAgendamentos);
        System.out.println("Depois do incremento: " + totalAgendamentos);
    }

    private static void remarcar(Agendamento a, LocalDateTime novo) {
        a.setHorario(novo);
        System.out.println("Dentro de remarcar: " + a);
    }

    private static void trocar(Agendamento a) {
        a = new Agendamento("Transportadora Y", 2, LocalDateTime.of(2026, 12, 7, 14, 0));
        System.out.println("Dentro de trocar: " + a);
    }

    private static void incrementar(int totalAgendamentos) {
        totalAgendamentos++;
        System.out.println("Dentro de incrementar: " + totalAgendamentos);
    }
}
