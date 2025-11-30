package Vista;

import Modelo.*;
import java.io.*;
import java.util.*;

public class Menus {
    private static final Scanner sc = new Scanner(System.in);
    private static List<Parte_Hardware> listaHardware = new ArrayList<>();
    private static final String ARCHIVO_DAT = "C:\\Users\\lolis\\OneDrive\\Escritorio\\partes_hardware.dat";
    private static final String ARCHIVO_JSON = "C:\\Users\\lolis\\OneDrive\\Escritorio\\partes_hardware.json";

    public static void ejecutarMenuPrincipal() {
        int opcionPrincipal;

        do {
            negocioLog.registrarAccion("Menú principal abierto");
            opcionPrincipal = mostrarMenuPrincipal();

            switch (opcionPrincipal) {
                case 1 -> menuInserta();
                case 2 -> menuVisualiza();
                case 3 -> menuCargaArchivo();
                case 4 -> {
                    mostrarMensaje("Saliendo del programa...");
                    negocioLog.registrarAccion("Cerrado");
                }
                default -> {
                    mostrarMensaje("Opción no válida, intenta de nuevo.");
                    negocioLog.registrarAccion("Opción inválida seleccionada");
                }
            }

        } while (opcionPrincipal != 4);
    }

    public static int mostrarMenuPrincipal() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Inserta");
        System.out.println("2. Visualiza");
        System.out.println("3. Carga Archivo");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public static void menuInserta() {
        int opcion;
        do {
            opcion = mostrarMenuInserta();

            if (opcion == 1) {
                insertarObjeto();
            }

        } while (opcion != 2);
    }

    public static int mostrarMenuInserta() {
        System.out.println("\n--- Menú Inserta ---");
        System.out.println("1. Insertar objeto");
        System.out.println("2. Regresar");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public static int mostrarMenuTipoObjeto() {
        System.out.println("\n¿Qué deseas insertar?");
        System.out.println("1. Procesador");
        System.out.println("2. Tarjeta Gráfica");
        System.out.println("3. Gabinete");
        System.out.println("4. Gabinete Gamer");
        System.out.print("Opción: ");
        int tipo = sc.nextInt();
        sc.nextLine();
        return tipo;
    }

    private static void insertarObjeto() {
        int tipo = mostrarMenuTipoObjeto();
        String tipoObjeto = "";

        switch (tipo) {
            case 1 -> {
                listaHardware.add(crearProcesador());
                tipoObjeto = "Procesador";
            }
            case 2 -> {
                listaHardware.add(crearTarjetaGrafica());
                tipoObjeto = "Tarjeta Gráfica";
            }
            case 3 -> {
                listaHardware.add(crearGabinete());
                tipoObjeto = "Gabinete";
            }
            case 4 -> {
                listaHardware.add(crearGabineteGamer());
                tipoObjeto = "Gabinete Gamer";
            }
            default -> {
                mostrarMensaje("Opción inválida.");
                negocioLog.registrarAccion("Opción inválida seleccionada");
                return;
            }
        }

        negocioLog.registrarAccion("Objeto insertado: " + tipoObjeto);
        mostrarMensaje("Objeto agregado a la lista correctamente.");
    }

    public static void menuVisualiza() {
        int opcion;
        do {
            opcion = mostrarMenuVisualiza();

            if (opcion == 1) {
                visualizarLista(listaHardware);
                negocioLog.registrarAccion("Lista de hardware visualizada");
            }

        } while (opcion != 2);
    }

    public static int mostrarMenuVisualiza() {
        System.out.println("\n--- Menú Visualiza ---");
        System.out.println("1. Visualizar Lista");
        System.out.println("2. Regresar");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public static void menuCargaArchivo() {
        int opcion;
        do {
            opcion = mostrarMenuCargaArchivo();

            switch (opcion) {
                case 1 -> guardarArchivos();
                case 2 -> cargarArchivo();
                case 3 -> mostrarMensaje("Regresando al menú principal...");
                default -> {
                    mostrarMensaje("Opción inválida.");
                    negocioLog.registrarAccion("Opción inválida seleccionada");
                }
            }

        } while (opcion != 3);
    }

    public static int mostrarMenuCargaArchivo() {
        System.out.println("\n--- Menú Carga Archivo ---");
        System.out.println("1. Guardar en Archivo");
        System.out.println("2. Cargar desde Archivo");
        System.out.println("3. Regresar");
        System.out.print("Elige una opción: ");
        return sc.nextInt();
    }

    public static Procesador crearProcesador() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Núcleos: ");
        int nucleos = sc.nextInt();
        System.out.print("Hilos: ");
        int hilos = sc.nextInt();
        sc.nextLine();
        return new Procesador(nombre, precio, nucleos, hilos);
    }

    public static Tarjeta_Grafica crearTarjetaGrafica() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Tamaño de Memoria (GB): ");
        int mem = sc.nextInt();
        sc.nextLine();
        return new Tarjeta_Grafica(nombre, precio, mem);
    }

    public static Gabinete crearGabinete() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        sc.nextLine();
        System.out.print("Formato (ATX, mATX, ITX...): ");
        String formato = sc.nextLine();
        return new Gabinete(nombre, precio, formato);
    }

    public static Gabinete_Gamer crearGabineteGamer() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        sc.nextLine();
        System.out.print("Formato: ");
        String formato = sc.nextLine();
        System.out.print("¿Tiene luces? (true/false): ");
        boolean luces = sc.nextBoolean();
        sc.nextLine();
        return new Gabinete_Gamer(nombre, precio, formato, luces);
    }

    public static void visualizarLista(List<Parte_Hardware> listaHardware) {
        if (listaHardware.isEmpty()) {
            System.out.println("No hay objetos en la lista.");
            return;
        }

        System.out.println("\n--- Lista de Hardware ---");
        for (int i = 0; i < listaHardware.size(); i++) {
            Parte_Hardware p = listaHardware.get(i);
            System.out.println((i + 1) + ". " + p.getClass().getSimpleName() + " -> " +
                    "Nombre: " + p.getNombre() +
                    ", Precio: $" + p.getPrecio() +
                    ", IVA: $" + String.format("%.2f", p.calcularIVA()) +
                    ", Precio Total: $" + String.format("%.2f", (p.getPrecio() + p.calcularIVA())));
        }
        System.out.println("Total de objetos en lista: " + listaHardware.size());
    }

    private static void guardarArchivos() {
        guardarArchivoDat();
        guardarArchivoJson();
        negocioLog.registrarAccion("Archivos guardados (.dat y .json)");
    }

    private static void guardarArchivoDat() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DAT))) {
            oos.writeObject(listaHardware);
            mostrarMensaje("Archivo .DAT guardado correctamente en: " + ARCHIVO_DAT);
            mostrarMensaje("Total de objetos guardados: " + listaHardware.size());
        } catch (IOException e) {
            mostrarError("al guardar el archivo .dat: " + e.getMessage());
        }
    }

    private static void guardarArchivoJson() {
        try (FileWriter writer = new FileWriter(ARCHIVO_JSON)) {
            StringBuilder json = new StringBuilder();
            json.append("[\n");

            for (int i = 0; i < listaHardware.size(); i++) {
                Parte_Hardware parte = listaHardware.get(i);
                json.append("  {\n");
                json.append("    \"tipo\": \"").append(parte.getClass().getSimpleName()).append("\",\n");
                json.append("    \"nombre\": \"").append(parte.getNombre()).append("\",\n");
                json.append("    \"precio\": ").append(parte.getPrecio()).append(",\n");
                json.append("    \"iva\": ").append(parte.calcularIVA()).append(",\n");
                json.append("    \"precio_total\": ").append(parte.getPrecio() + parte.calcularIVA());

                if (parte instanceof Procesador) {
                    Procesador p = (Procesador) parte;
                    json.append(",\n    \"nucleos\": ").append(p.getNucleos());
                    json.append(",\n    \"hilos\": ").append(p.getHilos());
                } else if (parte instanceof Tarjeta_Grafica) {
                    Tarjeta_Grafica tg = (Tarjeta_Grafica) parte;
                    json.append(",\n    \"memoria_gb\": ").append(tg.getTamMem());
                } else if (parte instanceof Gabinete_Gamer) {
                    Gabinete_Gamer gg = (Gabinete_Gamer) parte;
                    json.append(",\n    \"formato\": \"").append(gg.getFormato()).append("\"");
                    json.append(",\n    \"luces_rgb\": ").append(gg.getLuces());
                } else if (parte instanceof Gabinete) {
                    Gabinete g = (Gabinete) parte;
                    json.append(",\n    \"formato\": \"").append(g.getFormato()).append("\"");
                }

                json.append("\n  }");
                if (i < listaHardware.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
            json.append("]");

            writer.write(json.toString());
            mostrarMensaje("Archivo .JSON guardado correctamente en: " + ARCHIVO_JSON);
            mostrarMensaje("Total de objetos guardados: " + listaHardware.size());
        } catch (IOException e) {
            mostrarError("al guardar el archivo .json: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void cargarArchivo() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO_DAT))) {
            List<Parte_Hardware> cargada = (List<Parte_Hardware>) ois.readObject();
            listaHardware.clear();
            listaHardware.addAll(cargada);
            mostrarMensaje("Archivo .DAT cargado correctamente desde: " + ARCHIVO_DAT);
            mostrarMensaje("Total de objetos cargados: " + listaHardware.size());
            negocioLog.registrarAccion("Archivo .dat cargado");
        } catch (FileNotFoundException e) {
            mostrarMensaje("Archivo .dat no encontrado: " + ARCHIVO_DAT);
        } catch (IOException | ClassNotFoundException e) {
            mostrarError("al cargar el archivo .dat: " + e.getMessage());
        }
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void mostrarError(String error) {
        System.out.println("Error: " + error);
    }
}