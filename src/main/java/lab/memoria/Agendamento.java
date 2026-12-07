package lab.memoria;

import java.time.LocalDateTime;

public class Agendamento{

    private String transportadora;
    private int doca;
    private LocalDateTime horario;

    public Agendamento() {
    }

    public Agendamento(String transportadora, int doca, LocalDateTime horario) {
        this.transportadora = transportadora;
        this.doca = doca;
        this.horario = horario;
    }

    public String getTransportadora() {
        return transportadora;
    }

    public void setTransportadora(String transportadora) {
        this.transportadora = transportadora;
    }

    public int getDoca() {
        return doca;
    }

    public void setDoca(int doca) {
        this.doca = doca;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Agendamento{" +
                "transportadora='" + transportadora + '\'' +
                ", doca=" + doca +
                ", horario=" + horario +
                '}';
    }
}