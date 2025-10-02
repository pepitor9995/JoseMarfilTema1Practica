import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Ejercicios {
    // ! Ejercicio 3
    /*
     * Escribe un programa en Java que reciba por consola (desde el array de
     * String args, en el main) un directorio concreto del sistema y realice un
     * listado detallado de su contenido. Dicho listado debe redirigirse a un
     * fichero .csv con los siguientes campos:
     * nombre, tipo, tamaño, permisos. El fichero resultado debe
     * almacenarse en la propia carpeta del programa.
     */

    /**
     * Method visualizarDir
     * metodo que sirve para obtener el listado y devolverlo para ello se usa el
     * metodo inheritIO() para que el resultado se redireccione
     * 
     * @author <Jose Marfil>
     */
    public static boolean visualizarDir(String ruta) {
        File directorio = new File(ruta);

        if (directorio.exists()) {
            try {
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", directorio.getAbsolutePath());

                pb.inheritIO();
                pb.start();

                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            System.err.println("El directorio no existe");
            return false;
        }
    }

    /**
     * Method guardarDir
     * metodo que llama al metodo visualizarDir para mostrar el contenido del
     * directorio y escribimos un archivo .cvs en el cual guardamos información como
     * el nombre, tipo, tamaño, permisos usando el BufferedWriter y creando un
     * archivo dentro de el con new FileWreiter, hago un forEach de objetos Files y
     * voy escribiendo para ahorrar lineas de codigo he usado el operador ternario
     * el archivo .cvs se genera dentro del proyecto
     * 
     * @author <Jose Marfil>
     */
    public static void guardarDir(String ruta) {
        // ! no he redireccionado la salida porque en windows no hay forma de saber los
        // ! permisos salvo en powershell que es un comando muy grande y he decidido de
        // ! hacerlo de esta forma (En el metodo de abajo esta implementado como si
        // ! fuera ubuntu)
        if (visualizarDir(ruta)) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("Ejercicio3.cvs"))) {

                File directorio = new File(ruta);

                bw.write("nombre,tipo,tamaño,permisos");
                bw.newLine();

                for (File dir : directorio.listFiles()) {
                    bw.write(dir.getAbsolutePath() + "," + (dir.isDirectory() ? "Directorio" : "Archivo") + ","
                            + dir.length() + "," + (dir.canRead() ? "r" : "-")
                            + (dir.canWrite() ? "w" : "-") + (dir.canExecute() ? "x" : "-"));
                    bw.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Method ejercicio3Linux
     * ejercicio 3 en un metodo para ubuntu
     * 
     * @param String ruta
     * @author <Jose Marfil>
     */
    // ! este metodo no va a funcionar pero porque estoy en windows en ubuntu
    // ! funcionara
    public static void ejercicio3Linux(String ruta) {
        File directorio = new File(ruta);
        File salida = new File("salidaLinux.cvs");

        System.out.println(directorio.getAbsolutePath());

        try {
            ProcessBuilder pb = new ProcessBuilder("ls", "-lisa", directorio.getAbsolutePath());

            pb.redirectOutput(salida);
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ! Ejercicio 4
    /*
     * Complementa la clase desarrollada en el ejercicio anterior con otra que lea
     * su output(el fichero .csv) y realice ciertas acciones dependiendo del tipo de
     * fichero:
     * ● Si es un fichero de texto (.txt, .csv, etc) lo mostrará por pantalla.
     * ● Si es un directorio, listará su contenido.
     * ● Si es un ejecutable, mostrará por pantalla un resumen del mismo (nombre del
     * fichero y ruta absoluta del mismo).
     * ● Asegúrate de adaptar el fichero dependiendo de si el sistema operativo es
     * Windows o basado en Linux.
     */

    /**
     * Method lecturaOutput
     * metodo que muestra por pantalla el nombre si es un archivo de texto, listara
     * el contenido si es un directorio sacado del archivo que creo en el
     * metodo guardarDir
     * 
     * @author <JoseM Marfil>
     */
    public static void lecturaOutput() {
        try (BufferedReader br = new BufferedReader(new FileReader("Ejercicio3.cvs"))) {
            String linea;
            br.readLine();

            while ((linea = br.readLine()) != null) {
                String campos[] = linea.split(",");

                comprobarFicheroText(campos);
                comprobarDirectorio(campos);
                comprobarEjecutable(campos);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method comprobarFicheroTexto
     * metodo que sirve para comprobar si es un archivo de texto para ello miramos
     * si el archivo contiene alguna extension de texto y muestra el nombre junto un
     * mensaje indicando que es un archivo de text
     * 
     * @param File ruta
     * @author <Jose Marfil>
     */
    public static void comprobarFicheroText(String campo[]) {
        if (campo[1].equals("Archivo") &&
                (campo[0].endsWith(".txt") || campo[0].endsWith("cvs"))) {

            String camposNombre[] = campo[0].split("\\");

            System.out.println(camposNombre[camposNombre.length - 1] + " Es un archivo de texto");
        }
    }

    /**
     * Method comprobarDirectorio
     * metodo que comprueba que es un directorio y lo lista
     * 
     * @param type name
     * @return name
     * @author <author>
     */
    public static void comprobarDirectorio(String campo[]) {
        if (campo[1].equals("Directorio")) {
            try {
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", campo[0]);

                pb.inheritIO();
                Process p = pb.start();

                p.waitFor();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Method comprobarEjecutable
     * metodo que comprueba si es un archivo ejecutable y te muestra el nombre y
     * ruta absoluta
     * 
     * @param File ruta
     * @author <Jose Marfil>
     */
    public static void comprobarEjecutable(String campo[]) {
        // System.out.println(campo[0]);
        if (campo[0].endsWith(".exe")) {
            String camposNombre[] = campo[0].split("\\\\");

            System.out.println(
                    "El nombre del ejecutable es: " + camposNombre[1] +
                            "\nSu ruta absoluta es: " + campo[0]);
        }
    }
}
