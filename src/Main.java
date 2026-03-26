import java.util.ArrayList;

public class Main {

    static ArrayList<String> turnos = new ArrayList<>();

    public static void agregarPaciente(String nombre) {
        turnos.add(nombre);
    }

    public static String atenderSiguiente() {
        if (turnos.isEmpty()) {
            return "No hay pacientes en espera";
        }
        return turnos.remove(0);
    }

    public static void agregarUrgencia(String nombre) {
        turnos.add(0, nombre);
    }

    public static void mostrarCola() {
        System.out.println("Cola actual: " + turnos);
    }

    public static void estimarTiempoEspera(int minutosPorPaciente) {
        int total = turnos.size() * minutosPorPaciente;
        System.out.println("Tiempo estimado: " + total + " minutos");
    }

    public static void main(String[] args) {

        agregarPaciente("Juan Pérez");
        agregarPaciente("Ana López");
        agregarPaciente("Carlos Ruiz");

        mostrarCola();

        agregarUrgencia("URGENTE: María");
        mostrarCola();

        System.out.println("Atendiendo a: " + atenderSiguiente());
        mostrarCola();

        estimarTiempoEspera(15);
    }
}