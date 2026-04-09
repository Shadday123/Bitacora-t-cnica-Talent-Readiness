package dosw.bitacora.corte1.semana2.patrones.Ejercicio2;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Adapter que permite utilizar una impresora detallada
 * como si fuera una impresora simple.
 *
 * Esta clase adapta la interfaz esperada por el sistema
 * y delega la impresión a una  ImpresoraDetallada,
 * transformando el mensaje para incluir autor y fecha.
 */
public class Adapter implements Impresora {

    /**
     * Referencia a la impresora detallada que será adaptada.
     */
    private ImpresoraDetallada impresora;

    /**
     * Crea un Adapter que encapsula una impresora detallada.
     *
     * @param impresora la impresora detallada a adaptar
     */
    public Adapter(ImpresoraDetallada impresora) {
        this.impresora = impresora;
    }

    /**
     * Imprime un mensaje solicitando al usuario el autor y la fecha,
     * adapta el formato del mensaje y delega la impresión
     * a la impresora detallada.
     *
     * @param mensaje el texto principal del mensaje a imprimir
     */
    @Override
    public void imprimir(String mensaje) {
        String autor = pedirAutor();
        LocalDate fecha = pedirFecha();
        String superMensaje = convertirFormato(mensaje, autor, fecha);
        impresora.imprimir(superMensaje);
    }

    /**
     * Solicita al usuario el nombre del autor del mensaje.
     *
     * @return el nombre del autor ingresado por consola
     */
    private String pedirAutor() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del autor: ");
        return sc.nextLine();
    }

    /**
     * Solicita al usuario la fecha de creación del mensaje.
     *
     * @return la fecha ingresada como {@link LocalDate}
     */
    private LocalDate pedirFecha() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Año de creación del texto: ");
        int anio = sc.nextInt();

        System.out.print("Mes de creación de texto: ");
        int mes = sc.nextInt();

        System.out.print("Día de creación de texto: ");
        int dia = sc.nextInt();

        return LocalDate.of(anio, mes, dia);
    }

    /**
     * Convierte el mensaje original a un formato detallado,
     * incluyendo autor y fecha.
     *
     * @param mensaje el mensaje original
     * @param autor el autor del mensaje
     * @param fecha la fecha de creación del mensaje
     * @return el mensaje formateado como texto
     */
    private String convertirFormato(String mensaje, String autor, LocalDate fecha) {
        StringBuilder nuevoTexto = new StringBuilder();
        nuevoTexto.append(mensaje);
        nuevoTexto.append("\nAutor del texto = ").append(autor);
        nuevoTexto.append("\nFecha del texto = ").append(fecha.toString());
        return nuevoTexto.toString();
    }
}
