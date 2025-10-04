//-----
//Clase donde realizaremos import y export para guardar archivos de la fruteria
//-----

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.*;
import java.util.Scanner;

public class Fruteria {

    /*Si quisiera hacerlo dinamico(que el cliente pueda agregar varios archivos)
    esta linea de abajo no deberia estar(podria comentarse por ejemplo)
    de esta manera pediriamos el Paths.get en cada archivo que quisieramos crear, se comenta en cada caso mas abajo.*/
    private static Path RUTA = Paths.get("Inventario.txt");

    public static void main(String[] args) {
        boolean exit = false;
        List<Fruta> frutas = new ArrayList<>(); //Creamos una lista de frutas para guardar los objetos Fruta.
        Scanner scn = new Scanner(System.in); //Utilizamos el scn como atributo en la validacion de las funciones de Utils.

        System.out.println("====Fruteria`s Pepe!!====");

        while (!exit) { //Con este while controlamos el menu del programa.
            System.out.println("===MENU===");
            System.out.println("1. Añadir nuevo producto.");
            System.out.println("2. Listar prductos");
            System.out.println("3. Exportar nueva lista de productos");
            System.out.println("4. Importar nueva lista de productos");
            System.out.println("5. Salir");
            int option = Utils.readInt(scn, "Seleccione una opcion:");

            switch (option) {
                case 1: //Controlamos que el cliente pueda agregar mas productos.
                    boolean add = true;
                    while (add) {
                        int id = Utils.readInt(scn, "Ingrese el ID del producto:");
                        String nombre = Utils.readString(scn, "Ingrese el nombre del Producto:");
                        double precioKg = Utils.readDouble(scn, "Ingrese precio por Kg:");
                        int stockKg = Utils.readInt(scn, "Ingrese la canditdad que tiene en STOCK:");

                        Fruta f = new Fruta(id, nombre, precioKg, stockKg);
                        frutas.add(f);
                        System.out.println("Se ha agregado correctamente el nuevo producto:" + f.getNombre());
                        String resp = Utils.valSorN(scn, "Desea agregar otro producto? SI/NO:");
                        if (resp.equalsIgnoreCase("N")) {
                            add = false;
                        }
                    }
                    break;
                case 2: //Verificamos lo que hay en nuestro archivo actual.
                    if (frutas.isEmpty()) {
                        System.out.println("No hay productos cargados en memoria.");
                    } else {
                        System.out.println("Listando inventario actual: " + RUTA);
                        for (Fruta f : frutas) {
                            System.out.println(f.getId() + ";" + f.getNombre() + ";" + f.getPrecioKg() + ";" + f.getStockKg());
                        }
                    }
                    break;
                case 3:
                    /*Si quisieramos dinamismo, deberiamos pedir aqui al cliente el nombre del archivo antes del BufferedWriter,
                    manera tal que  guardariamos ese nombre de archivo que nos da el cliente en una variable que utilizaremos en
                    Paths.get(nombreVariable + ".txt")
                    Habria que verificar si el nombre del archivo ya existe e implementar una logica nueva para sobreescrivirlo o no.*/
                    System.out.println("Exportando archivo: " + RUTA);
                    try (
                            BufferedWriter bw = Files.newBufferedWriter(RUTA, StandardCharsets.UTF_8);
                    ) {
                        for (Fruta f : frutas) {
                            bw.write(f.getId() + ";" + f.getNombre() + ";" + f.getPrecioKg() + ";" + f.getStockKg());
                            bw.newLine();
                        }
                        System.out.println("Se ha actualizado su inventario de productos en: " + RUTA.toAbsolutePath());
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                case 4:
                    /*Si quisieramos hacerlo dinamico, deberiamos pedir aqui al cliente el nombre del archivo a importar antes del
                    BufferedReader, es importante que agrege la extension del archivo por ejemplo .txt para luego contruir la ruta,
                    guardamos el nombre del archivo en una variable y realizamos el
                    Paths.get(nombreVariable)
                    hay que implementar una logica para verificar si el archivo existe o no y luego seguir con la ejecucion del programa.*/
                    if (Files.exists(RUTA)) { //Si no hay archivo con el nombre indicado evitamos que salte un error.
                        System.out.println("Importando archivo: " + RUTA);
                        List<Fruta> read = new ArrayList<>();
                        try (
                                BufferedReader br = Files.newBufferedReader(RUTA, StandardCharsets.UTF_8);
                        ) {
                            String linea;
                            while ((linea = br.readLine()) != null) {
                                String[] parts = linea.split(";", -1);
                                if (parts.length != 4) {
                                    System.err.println("Linea con formato inesperado: " + linea);
                                    continue;
                                    //Copiado exactamente del archivo de clase.
                                }
                                try {
                                    int Id = Integer.parseInt(parts[0]);
                                    String Nombre = parts[1];
                                    double PrecioKg = Double.parseDouble(parts[2]);
                                    int StockKg = Integer.parseInt(parts[3]);
                                    read.add(new Fruta(Id, Nombre, PrecioKg, StockKg));
                                } catch (NumberFormatException ex) {
                                    System.err.println("⚠\uFE0FError parseando numero en linea: " + linea);
                                }
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Importado desde archivo TXT: " + RUTA);
                        read.forEach(System.out::println);
                    } else {
                        System.out.println("El archivo no existe");
                    }
                    break;
                case 5:
                    exit = true;
                    System.out.println("Adios!!");
                    System.out.println("=====CERRANDO PROGRAMA=====");
                    break;
                default:
                    System.out.println("⚠\uFE0FOpcion no valida.");
            }
        }
    }
}
