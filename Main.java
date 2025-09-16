package urbanbike;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Crear lista mixta de bicicletas
        List<Bicicleta> flota = new ArrayList<>();

        // Crear bicicletas eléctricas
        BicicletaElectrica elec1 = new BicicletaElectrica("Specialized", "Turbo Vado", 20.5, "Aluminio", 28,
                "ELE2024001", "ID-E001", 10.5, 250, 45.0
        );

        BicicletaElectrica elec2 = new BicicletaElectrica("Trek", "Powerfly", 22.3, "Carbono", 29,
                "ELE2024002", "ID-E002", 12.0, 350, 50.0
        );

        // Crear bicicletas mecánicas
        BicicletaMecanica meca1 = new BicicletaMecanica("Scott", "Scale", 12.8, "Carbono", 29,
                "MEC2024001", "ID-M001", 21, "DISCO", true
        );

        BicicletaMecanica meca2 = new BicicletaMecanica("Giant", "Escape", 14.2, "Aluminio", 28,
                "MEC2024002", "ID-M002", 18, "V-BRAKE", false
        );

        // Agregar a la flota
        flota.add(elec1);
        flota.add(elec2);
        flota.add(meca1);
        flota.add(meca2);

        // Simular cambios de estado
        elec1.setEstadoActual("EN_USO");
        meca1.setEstadoActual("EN_MANTENIMIENTO");
        elec2.setNivelCargaActualPorcentaje(65.5);

        // Recorrer lista con polimorfismo
        System.out.println("=== ESTADO DE LA FLOTA ===");
        for (Bicicleta bici : flota) {
            bici.mostrarEstado();
            System.out.println("-----------------------------");
        }

        // Simular registro de mantenimiento
        System.out.println("\n REGISTRO DE MANTENIMIENTO");
        meca1.registrarMantenimiento(LocalDate.now());
        meca1.mostrarEstado();
    }
}