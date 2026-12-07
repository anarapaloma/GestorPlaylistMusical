import java.util.ArrayList;
import java.util.List;

public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamano;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamano() {
        return tamano;
    }

    // Inserción al inicio ("Reproducir siguiente")
    public void agregarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = cola = nuevo;
            actual = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
        }
        tamano++;
    }

    // Inserción al final ("Agregar a la cola")
    public void agregarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = cola = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamano++;
    }

    // Inserción después de una canción específica por título (entre nodos o al final)
    public boolean insertarDespuesDeTitulo(String tituloReferencia, Cancion nuevaCancion) {
        if (estaVacia()) {
            return false;
        }

        Nodo recorrer = cabeza;
        while (recorrer != null) {
            if (recorrer.getCancion().getTitulo().equalsIgnoreCase(tituloReferencia)) {
                Nodo nuevo = new Nodo(nuevaCancion);
                nuevo.setSiguiente(recorrer.getSiguiente());
                recorrer.setSiguiente(nuevo);

                if (recorrer == cola) {
                    cola = nuevo;
                }
                tamano++;
                return true;
            }
            recorrer = recorrer.getSiguiente();
        }
        return false;
    }

    // Inserción en una posición específica (índice base 1)
    public boolean insertarEnPosicion(int posicion, Cancion cancion) {
        if (posicion < 1 || posicion > tamano + 1) {
            return false;
        }
        if (posicion == 1) {
            agregarAlInicio(cancion);
            return true;
        }
        if (posicion == tamano + 1) {
            agregarAlFinal(cancion);
            return true;
        }

        Nodo anterior = cabeza;
        for (int i = 1; i < posicion - 1; i++) {
            anterior = anterior.getSiguiente();
        }

        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        tamano++;
        return true;
    }

    // Búsqueda por título o artista (retorna descripciones con posición 1-based)
    public List<String> buscar(String criterio) {
        List<String> resultados = new ArrayList<>();
        Nodo recorrer = cabeza;
        int posicion = 1;

        while (recorrer != null) {
            Cancion c = recorrer.getCancion();
            boolean coincideTitulo = c.getTitulo().toLowerCase().contains(criterio.toLowerCase());
            boolean coincideArtista = c.getArtista().toLowerCase().contains(criterio.toLowerCase());

            if (coincideTitulo || coincideArtista) {
                resultados.add("Posición #" + posicion + " -> " + c.toString());
            }
            recorrer = recorrer.getSiguiente();
            posicion++;
        }
        return resultados;
    }

    // Eliminación por ID (maneja lista vacía, único elemento, cabeza y cola)
    public boolean eliminarPorId(int id) {
        if (estaVacia()) {
            return false;
        }

        // Caso 1: Un solo elemento
        if (cabeza == cola && cabeza.getCancion().getId() == id) {
            cabeza = cola = actual = null;
            tamano = 0;
            return true;
        }

        // Caso 2: Eliminar cabeza
        if (cabeza.getCancion().getId() == id) {
            if (actual == cabeza) {
                actual = cabeza.getSiguiente();
            }
            cabeza = cabeza.getSiguiente();
            tamano--;
            return true;
        }

        // Caso 3: Buscar en nodos intermedios o cola
        Nodo anterior = cabeza;
        Nodo recorrer = cabeza.getSiguiente();

        while (recorrer != null) {
            if (recorrer.getCancion().getId() == id) {
                if (actual == recorrer) {
                    actual = recorrer.getSiguiente() != null ? recorrer.getSiguiente() : cabeza;
                }
                anterior.setSiguiente(recorrer.getSiguiente());
                if (recorrer == cola) {
                    cola = anterior;
                }
                tamano--;
                return true;
            }
            anterior = recorrer;
            recorrer = recorrer.getSiguiente();
        }
        return false;
    }

    // Eliminación por título (primera coincidencia, cuidando todos los casos borde)
    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola && cabeza.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
            cabeza = cola = actual = null;
            tamano = 0;
            return true;
        }

        if (cabeza.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
            if (actual == cabeza) {
                actual = cabeza.getSiguiente();
            }
            cabeza = cabeza.getSiguiente();
            tamano--;
            return true;
        }

        Nodo anterior = cabeza;
        Nodo recorrer = cabeza.getSiguiente();

        while (recorrer != null) {
            if (recorrer.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                if (actual == recorrer) {
                    actual = recorrer.getSiguiente() != null ? recorrer.getSiguiente() : cabeza;
                }
                anterior.setSiguiente(recorrer.getSiguiente());
                if (recorrer == cola) {
                    cola = anterior;
                }
                tamano--;
                return true;
            }
            anterior = recorrer;
            recorrer = recorrer.getSiguiente();
        }
        return false;
    }

    // Simulación: avanzar a la siguiente canción
    public String avanzarSiguienteCancion() {
        if (estaVacia()) {
            return "La playlist está vacía. No hay canciones para reproducir.";
        }
        if (actual == null) {
            actual = cabeza;
        } else if (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        } else {
            return "Has llegado al final de la playlist. Última canción: " + actual.getCancion();
        }
        return "Reproduciendo ahora -> " + actual.getCancion();
    }

    // Simulación: duración total acumulada en segundos
    public int getDuracionTotalSegundos() {
        int total = 0;
        Nodo recorrer = cabeza;
        while (recorrer != null) {
            total += recorrer.getCancion().getDuracionSegundos();
            recorrer = recorrer.getSiguiente();
        }
        return total;
    }

    public String getDuracionTotalFormateada() {
        int total = getDuracionTotalSegundos();
        int minutos = total / 60;
        int segundos = total % 60;
        return String.format("%02d:%02d (%d seg)", minutos, segundos, total);
    }

    public void mostrarPlaylist() {
        if (estaVacia()) {
            System.out.println("La playlist está vacía.");
            return;
        }
        System.out.println("\n--- PLAYLIST ACTUAL (" + tamano + " canciones) ---");
        Nodo recorrer = cabeza;
        int pos = 1;
        while (recorrer != null) {
            String marcaActual = (recorrer == actual) ? "  <-- ACTUAL" : "";
            String marcaExtremos = "";
            if (recorrer == cabeza && recorrer == cola) {
                marcaExtremos = " [CABEZA / COLA]";
            } else if (recorrer == cabeza) {
                marcaExtremos = " [CABEZA]";
            } else if (recorrer == cola) {
                marcaExtremos = " [COLA]";
            }
            System.out.println(pos + ". " + recorrer.getCancion() + marcaExtremos + marcaActual);
            recorrer = recorrer.getSiguiente();
            pos++;
        }
        System.out.println("Duración total acumulada: " + getDuracionTotalFormateada());
    }
}