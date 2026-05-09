public class Alumno {
    int matricula;
    String nombre, carrera;
    double promedio;

    public Alumno(int matricula, String nombre, String carrera, double  promedio) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public Alumno() {}

    public void mostrarFicha(){
        System.out.println("MATRICULA: "+this.matricula);
        System.out.println("NOMBRE: "+this.nombre);
        System.out.println("CARRERA: "+this.carrera);
        System.out.println("PROMEDIO: "+this.promedio);
    }

    public void estaAprobado(){
        if(this.promedio>=6){
            System.out.println("PROMEDIO APROBADO");
        }else {
            System.out.println("NO APROBADO");
        }
    }
}
