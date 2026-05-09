public class Main {
    public static void main(String[] args) {
        Alumno alumno1 = new Alumno(12345, "Angel", "REDES", 8.9);
        Alumno alumno2 = new Alumno(9876, "PEPE", "ING. SOFTWARE", 5);

        alumno1.mostrarFicha();
        alumno1.estaAprobado();
        alumno2.mostrarFicha();
        alumno2.estaAprobado();

    }
}