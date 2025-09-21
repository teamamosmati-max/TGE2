package borradorotro.Principal;

import persistencia.*;
import datos.*;
import entradaDatos.*;

public class MenuCursos {

    /*
    Atributos
     */
    // los atributos son estaticos para que haya un solo archivo, un solo registro temporal y un solo objeto curso que se use en todo el menú.
    private static Archivo archivoCur;
    private static Registro reg;
    private static Cursos cur;

    /*
    Constructor
     */
    MenuCursos() {
        try {
            // Crea un objeto Archivo para "Cursos.dat"(archivo físico en disco) usando un objeto Curso como plantilla del tipo de registro
            setArchivoCur(new Archivo("Cursos.dat", new Cursos()));
        } catch (ClassNotFoundException e) {
            // Si la clase Curso no se reconoce correctamente, muestra un error y termina el programa
            System.out.println("Error al crear los descriptores de archivos: " + e.getMessage());
            System.exit(1);
        }

        // Crea un registro vacío que servirá para leer o grabar datos
        setReg(new Registro());

        // Crea un objeto Curso temporal que se usará para cargar o mostrar datos
        setCur(new Cursos());

        // Asocia el curso temporal al registro para que el registro pueda manejar los datos de Curso
        getReg().setDatos(getCur());
    }

    /*
    MÉTODOS
     */
    //Ese método sirve para **crear y devolver un registro nuevo con los datos de un curso ingresados por consola, listo para guardarse en el archivo**.
    public static Registro leerCurso() {
        // Creamos un nuevo registro vacío que contendrá los datos del curso
        Registro aux = new Registro();

        // Llamamos al método que carga los datos del curso por consola
        // El parámetro 0 indica que se deben cargar todos los campos
        getCur().cargarDatos(0);

        // Asignamos el código del curso como número de orden del registro
        // Esto identifica la posición del registro en el archivo
        aux.cargarNroOrden(getCur().getCodCurso());

        // Asignamos todos los datos del curso al registro
        aux.setDatos(getCur());

        // Marcamos el registro como activo para que pueda guardarse en el archivo
        aux.setEstado(true);

        // Devolvemos el registro listo para agregarlo al archivo
        return aux;

        /* NOTA:
     * No usamos la instancia global 'reg' porque modificaríamos la misma memoria
     * cada vez que se lea o cargue otro curso. 
     * Al crear un registro nuevo (aux) cada vez, trabajamos con datos independientes.
         */
    }

    /*
    MENU
     */
    public void mostrarOpciones() {
        System.out.println("  ");
        System.out.println("--Control de curso--");
        System.out.println("1. Altas");
        System.out.println("2. Listado de cursos");
        System.out.println("0. Salir");
    }

    public void menuCursos() {
        int op;
        do {
            mostrarOpciones();
            System.out.print("Ingrese opcion: ");
            op = Consola.leerEntero();
            switch (op) {
                case 1:
                    System.out.println("Ingrese los datos del registro de Curso: ");
                    setReg(leerCurso());
                    getArchivoCur().cargarUnRegistro(getReg());
                    break;
                case 2:
//                    mostrarCursos();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Intente nuevamente");
            }
        } while (op != 0);
    }

    /*
    Setters y getters
     */
    public static Archivo getArchivoCur() {
        return archivoCur;
    }

    public static Registro getReg() {
        return reg;
    }

    public static Cursos getCur() {
        return cur;
    }

    private static void setArchivoCur(Archivo aArchivoCur) {
        archivoCur = aArchivoCur;
    }

    private static void setReg(Registro aReg) {
        reg = aReg;
    }

    private static void setCur(Cursos aCur) {
        cur = aCur;
    }

}
