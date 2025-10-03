/*
CC2008 – Programación Orientada a Objetos
Semestre II, 2025 | Ejercicio 5 – Polimorfismo – Procesos
Autor: Juan Jose Herrarte | Fecha: 2025-10-03 | Últ. edición: 2025-10-03
*/

public class Principal {
    public static void main(String[] args) {
        Planificador plan = new Planificador();

        plan.agregarProceso(new ProcesoCPU(101, "Compilador C"));
        plan.agregarProceso(new ProcesoIO(202, "Cliente HTTP"));
        plan.agregarProceso(new Daemon(303, "sshd"));
        plan.agregarProceso(new ProcesoCPU(104, "Render 3D"));
        plan.agregarProceso(new ProcesoIO(205, "Lectura Disco"));

        System.out.println("== Procesos registrados ==");
        for (Proceso p : plan.getProcesos()) {
            System.out.println(p.toString());
        }

        System.out.println("\n== Ejecutando procesos ==");
        plan.ejecutarProcesos();
        System.out.println("Ejecución completada.");
    }
}
