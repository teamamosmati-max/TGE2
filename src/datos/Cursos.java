package datos;

import entradaDatos.Consola;
import java.io.IOException;
import java.io.RandomAccessFile;
import persistencia.*;

public class Cursos implements Grabable {

    /*
    ATRIBUTOS
     */
    private int codCurso;
    private String nomCurso;
    private int cantidadHoras;
    private double cuotaMensual;
    private boolean estado;

    /*
    CONSTRUCTOR
     */
    public Cursos() {
        this.codCurso = 0;
        this.nomCurso = "";
        this.cantidadHoras = 0;
        this.cuotaMensual = 0;
        this.estado = false;
    }

    /*
    TAMAÑO REGISTRO Y ARCHIVO
     */
    private static int TAMARCHIVO = 100; // cantidad de registros que tendra el archivo
    private static int TAMAREG = 77; // cantidad de bytes que tendrá el registro

    /*
    MÉTODOS DE GRABABLE
     */
    @Override
    public int tamRegistro() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int tamArchivo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void grabar(RandomAccessFile a) {
        try {
            a.writeInt(codCurso);
            Registro.writeString(a, nomCurso, 30);
            // el metodo es estatico se convoca con el nombre de la clase
            
        } catch (IOException e) {
            System.out.println("Error al grabar el registro: " + e.getMessage());
            System.exit(1);
        }
    }

    @Override
    public void leer(RandomAccessFile a, int val) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void mostrarRegistro(int val, boolean activo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void cargarDatos(int val) {
        if (val == 0) {
            cargarCodCurso();
            cargarNomCurso();
            cargarCantidadHoras();
            cargarCuotaMensual();
            cargarEstado();

        }
    }

    public void cargarCodCurso() {
        System.out.println("Ingrese el codigo del Curso: ");
        int elem = Consola.leerEntero();
        setCodCurso(elem);
    }

    public void cargarNomCurso() {
        System.out.println("Ingrese el nombre del Curso: ");
        String elem = Consola.leerString();
        setNomCurso(elem);
    }

    public void cargarCantidadHoras() {
        System.out.println("Ingrese la cantidad de horas del Curso: ");
        int elem = Consola.leerEntero();
        setCantidadHoras(elem);
    }
    
    public void cargarCuotaMensual(){
        System.out.println("Ingrese la cuota mensual");
        double elem = Consola.leerPtoFlotante();
        setCuotaMensual(elem);
    }
    
    public void cargarEstado(){
        System.out.println("Ingrese el estado (1) habilitado (2) desahabilitado:");
        int elem = Consola.leerEntero();
        if (elem == 1) {
            setEstado(true);
        }else if(elem == 2){
            setEstado(false);
        }
    }

    /*
    Setters y getters
     */
    private void setCodCurso(int codCurso) {
        this.codCurso = codCurso;
    }

    private void setNomCurso(String nomCurso) {
        this.nomCurso = nomCurso;
    }

    private void setCantidadHoras(int cantidadHoras) {
        this.cantidadHoras = cantidadHoras;
    }

    private void setCuotaMensual(double cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    private void setEstado(boolean estado) {
        this.estado = estado;
    }

    private static void setTAMARCHIVO(int aTAMARCHIVO) {
        TAMARCHIVO = aTAMARCHIVO;
    }

    private static void setTAMAREG(int aTAMAREG) {
        TAMAREG = aTAMAREG;
    }

    public int getCodCurso() {
        return codCurso;
    }

    public String getNomCurso() {
        return nomCurso;
    }

    public int getCantidadHoras() {
        return cantidadHoras;
    }

    public double getCuotaMensual() {
        return cuotaMensual;
    }

    public boolean isEstado() {
        return estado;
    }

    public static int getTAMARCHIVO() {
        return TAMARCHIVO;
    }

    public static int getTAMAREG() {
        return TAMAREG;
    }

}
