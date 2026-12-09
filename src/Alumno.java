public class Alumno {
    
    public static final String FICHA= """
                                        FICHA DEL ALUMNO
                                        =======================

                                        Nombre: %s
                                        Ciclo: %s - %s
                                        Beca: %s
                                        =======================
                                        """;

    public static final String MSG_BECADO = "Está becado";
    public static final String MSG_NO_BECADO = "No está becado";
    public static final String GRADO_MEDIO = "Grado Medio";
    public static final String GRADO_SUPERIOR = "Grado Superior";

    private String nombre;
    private Ciclo ciclo;
    private boolean becado;

    public Alumno(String nombre, Ciclo ciclo, boolean becado){
        this.nombre = nombre;
        this.becado = becado;
        this.ciclo = ciclo;
    }

    public String generarFicha(){
        String grado = ciclo == Ciclo.SMR?GRADO_MEDIO:GRADO_SUPERIOR; 
          

        return String.format(FICHA, nombre, ciclo, grado, becado?MSG_BECADO:MSG_NO_BECADO);
    }

}
