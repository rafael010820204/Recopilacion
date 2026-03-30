import java.time.LocalDate;
public class Futbol {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        p1.nacimiento = LocalDate.of(1950, 3, 2); // Corregido: 'of' en minúscula
        p1.name = "Sigmotoa";
        p1.id = 1;
        p1.nacionalidad = "Colombiano";
        p1.altura = 1.93;
        p1.peso = 81.3;
        Persona p2 = new Persona();
        p2.name = "Yonaiker";
        p2.id = 2;
        p2.nacionalidad = "Venezuela";
        Persona p3 = new Persona();
        p3.name = "Messi";
        p3.id = 3;
        p3.nacionalidad = "Argentina";
        System.out.println("Registro 1: " + p1.mostrar());
        System.out.println("Registro 2: " + p2.mostrar());
        System.out.println("Registro 3: " + p3.mostrar());
    }
}