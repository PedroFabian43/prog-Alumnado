public class App {
    public static void main(String[] args) throws Exception {
        
        
        Alumno al1;
        Alumno al2;
        Alumno al3;

        al1 = new Alumno("Juan", Ciclo.SMR, true);
        System.out.println(al1.generarFicha());
        al2 = new Alumno("Maria", Ciclo.DAW, false);
        System.out.println(al2.generarFicha());
        al3 = new Alumno("Pepe", Ciclo.DAM, true);
        System.out.println(al3.generarFicha());

    }
}
