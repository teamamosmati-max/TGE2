package borradorotro.Principal;
import entradaDatos.*;
public class MenuPrincipal {

    /*
    Atributos
     */
    private MenuCursos miCurso;
    private MenuPersonas miPersona;

    /*
    Constructor
     */
    public MenuPrincipal() {
        miCurso = new MenuCursos();
        miPersona = new MenuPersonas();
    }

    /*
    Menu
     */
    public void mostrarOpciones() {
        System.out.println("  ");
        System.out.println("----- MENU PRINCIPAL -----");
        System.out.println("1. Control de Cursos");
        System.out.println("2. Actualizacion de alumnos");
        System.out.println("3. Cálculo y pagos de cuotas");
        System.out.println("4. Resumen financiero");
        System.out.println("0. Salir");
    }

    public void menu() {
        int op;
        do {
            mostrarOpciones();
            System.out.print("Opcion: ");
            op = Consola.leerEntero();
            switch (op) {
                case 1:
                    miCurso.menuCursos();
                    break;
                case 2:
//                    miPersona.menuPersonas();
                    break;
                case 3:
                    //calculo y pago de cuotas
                    break;
                case 4:
                    //resumen Financiero
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Intente nuevamente");
            }
        } while (op != 0);
    }

    /*
    MAIN
     */
    public static void main(String[] args) {
        MenuPrincipal miMenuPrincipal = new MenuPrincipal();
        miMenuPrincipal.menu();
    }

}
