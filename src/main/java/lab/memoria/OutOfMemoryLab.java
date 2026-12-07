package lab.memoria;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class OutOfMemoryLab {

    public static void main(String[] args) {
        String modo = args.length > 0 ? args[0] : "";
        LocalDate data = LocalDate.of(2026, 12, 7);
        LocalTime hora = LocalTime.of(10, 0);
        LocalDateTime horarioCompartilhado = LocalDateTime.of(data, hora);
        List<Agendamento> agendamentos = new ArrayList<>();
        int quantidade = 0;

        try {
            while (true) {
                LocalDateTime horario = switch (modo) {
                    case "compartilhado" -> horarioCompartilhado;
                    case "componentes" -> LocalDateTime.of(2026, 12, 7, 10, 0);
                    default -> LocalDateTime.of(data, hora);
                };
                agendamentos.add(new Agendamento("Transportadora X", 5, horario));
                quantidade++;
            }
        } catch (OutOfMemoryError erro) {
            agendamentos = null;
            System.out.println("Agendamentos adicionados: " + quantidade);
        }
    }
}
