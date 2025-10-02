import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio6 {
    /**
     * Method menu
     * menu que te da una serie de opciones para poder listar, copiar, comprimir,
     * descargar, salir
     * 
     * @author <Jose Marfil>
     */
    public void menu() {
        System.out.println(
                "1: listar directorio \n2: copiar fichero/directorio \n3: comprimir fichero/directorio \n4: descargar fichero desde una URL \n5: salir");

        Scanner sc = new Scanner(System.in);
        int opcion = sc.nextInt();
        sc.nextLine();// para limpiar el buffer ya que sino no deja escribir despues en los
                      // sc.nextLine();
        String ruta;
        String rutaDestino;

        switch (opcion) {
            case 1 -> {
                System.out.println("Escribe el directorio que quieres listar");
                ruta = sc.nextLine();

                this.listarMenu(ruta);
            }
            case 2 -> {
                System.out.println("Escribe el fichero/directorio que que quieres copiar");
                ruta = sc.nextLine();
                System.out.println("Indica donde quieres copiar el fichero/directorio");
                rutaDestino = sc.nextLine();

                this.copiarMenu(ruta, rutaDestino);
            }
            case 3 -> {
                System.out.println("Escribe el fichero/directorio que quieres comprimir");
                ruta = sc.nextLine();

                this.comprimirFile(ruta);
            }
            case 4 -> {
                System.out.println("Escribe URL que quieres descargar");
                ruta = sc.nextLine();
            }
            case 5 -> {
                System.out.println("has salido");
                System.out.println("La siguiente vez prueba a ir al casino en vez de preguntar por la cara");
            }

            default -> {
                System.out.println("opcion incorrecta selecciona una opcion correcta por favor");
                menu();
            }
        }
        sc.close();
    }

    /**
     * Method listarMenu
     * metodo que devuelve un menu con opciones para saber como listar
     * 
     * @param String ruta
     * @author <Jose Marfil>
     */
    public void listarMenu(String ruta) {
        System.out.println("-s: Listado simple\n-d: Listado destallado\n-t: Listado por tipos\n-m: Listado ordenado");

        Scanner sc = new Scanner(System.in);
        String opcion = sc.nextLine();
        File directorio = new File(ruta);

        if (directorio.isDirectory()) {
            switch (opcion) {
                case "-s" -> {
                    listadoSimple(directorio);
                }
                case "-d" -> {
                    listadoDetallado(directorio);
                }
                case "-t" -> {
                    listadoDetallado(directorio);
                }
                case "-m" -> {
                    listadoFechaMod(directorio);
                }
                default -> {
                    System.err.println("Elige una opcion valida");
                    listarMenu(ruta);
                }
            }
        } else
            System.err.println("No es un directorio o no existe");
        sc.close();
    }

    /**
     * Method listadoSimple
     * metodo que muestra los ficheros/directorio de la ruta pasada para listar
     * usando la clase ProcessBuider
     * 
     * @param File ruta
     * @author <Jose Marfil>
     */
    public void listadoSimple(File ruta) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", "/B", ruta.getAbsolutePath());

            pb.inheritIO();
            pb.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method listadoDetallado
     * metodo que muestra el nombre, tipo fecha y hora de los archivos/directorios
     * del directorio a listar usando la clase ProcessBuider
     * 
     * @param File ruta
     * @author <Jose Marfil>
     */
    public void listadoDetallado(File ruta) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", ruta.getAbsolutePath());

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method listadoTipo
     * metodo que te pide que tipo de archivos quieres visualizar en una ruta se usa
     * el Scanner para saber el tipo de archivo queremos y despues usando la clase
     * ProcessBuider para listar
     * 
     * @param File Ruta
     * @author <Jose Marfil>
     */
    public void listadoTipo(File ruta) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escribe el tipo de archivo que quieres recuerda escribir el punto");
        String tipo = sc.nextLine();
        sc.close();

        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", "/B", ruta.getAbsolutePath() + "\\*" + tipo);

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method listarFechaMod
     * metodo que devuelve en orden de la fecha de modificación
     * 
     * @param File ruta
     * @author <Jose Marfil>
     */
    public void listadoFechaMod(File ruta) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir", ruta.getAbsolutePath(), "/T:W", "/O:-D");

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method copiarMenu
     * menu que devuelve unas opciones para eleguir que copiar
     * 
     * @param String ruta
     * @author <Jose Marfil>
     */
    public void copiarMenu(String rutaCopiar, String rutaPegar) {
        System.out.println("-f: fichero Concreto\n-ds: directorio copia simple\n-dr directorio copia recursiva");

        Scanner sc = new Scanner(System.in);
        String opcion = sc.nextLine();
        sc.close();

        File copia = new File(rutaCopiar);
        File destino = new File(rutaPegar);
        if (copia.exists() && (destino.exists() && destino.isDirectory())) {
            switch (opcion) {
                case "-f" -> {
                    if (copia.isFile()) {
                        copiaFicheroConcreto(copia, destino);
                    } else
                        System.err.println("No se puede copiar de esta forma un directorio esto es para ficheros");
                }
                case "-ds" -> {
                    if (copia.isDirectory()) {
                        copiaDirectorioSimple(copia, destino);
                    } else
                        System.err.println("No se puede copiar de esta forma un archivo");
                }
                case "-dr" -> {
                    if (copia.isDirectory()) {
                        copiaDirectorioRecursiva(copia, destino);
                    } else
                        System.err.println("No se puede copiar de esta forma un archivo");
                }
                default -> {
                    System.err.println("Elige una opcion valida");
                }
            }
        } else
            System.err.println("El fichero o directorio no existe");
    }

    /**
     * Method copiaFicheroConcreto
     * metodo para copiar un fichero de una ruta a otra ruta
     * 
     * @param File copia
     * @param File destino
     * @author <Jose Marfil>
     */
    public void copiaFicheroConcreto(File copia, File destino) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "copy", copia.getAbsolutePath(),
                    destino.getAbsolutePath());

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method copiaDirectorioSimple
     * metodo para copiar de forma simple un directorio a otro
     * 
     * @param File copia
     * @param File destino
     * @author <Jose Marfil>
     */
    public void copiaDirectorioSimple(File copia, File destino) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "xcopy", copia.getAbsolutePath(),
                    destino.getAbsolutePath());

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method copiaDirectorioRecursiva
     * metodo para copiar de forma recursiva un directorio a otro
     * 
     * @param File copia
     * @param File destino
     * @author <Jose Marfil>
     */
    public void copiaDirectorioRecursiva(File copia, File destino) {
        try {
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "xcopy", copia.getAbsolutePath(),
                    destino.getAbsolutePath(), "/E");

            pb.inheritIO();
            pb.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method compresiónDirigida
     * metodo que comprime segun un directorio introducido por directorio
     * 
     * @param type name
     * @return name
     * @author <author>
     */

    /**
     * Method comprimirMenu
     * menu que se despliega opciones para comprimir por defecto o diciendo una ruta
     * 
     * @param type name
     * @return name
     * @author <author>
     */
    public void comprimirMenu() {
    }

    /**
     * Method comprimirFile
     * metodo que convierte en un String en un archivo file y lo comprime en la ruta
     * del programa
     * 
     * @param String ruta
     * @author <Jose Marfil>
     */
    public void comprimirFile(String ruta) {
        File path = new File(ruta);

        if (path.exists()) {
            try {
                ProcessBuilder pb = new ProcessBuilder("powershell", "-Command", "Compress-Archive -Path '"
                        + path.getAbsolutePath()
                        + "' -DestinationPath 'comprimidoejercicio6.zip'");

                pb.inheritIO();
                pb.start();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else
            System.err.println("No es ni un fichero ni un directorio");
    }

    public static void main(String[] args) {
        Ejercicio6 pepe = new Ejercicio6();
        // pepe.obtenerRutaProyecto();
        pepe.comprimirFile("C:\\Users\\pepe\\caca.txt");
    }
}
