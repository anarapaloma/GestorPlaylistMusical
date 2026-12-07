# 🎵 Gestor de Playlist Musical (Lista Enlazada Simple en Java)

Aplicación de consola en Java que simula la lista de reproducción de una plataforma de música implementando una **lista enlazada simple** con referencias explícitas a `cabeza`, `cola` y `actual`.

## Estructura del Proyecto
* `src/Cancion.java`: Modelo con `id`, `titulo`, `artista`, `duracionSegundos` y formato `mm:ss`.
* `src/Nodo.java`: Nodo de la lista enlazada simple con referencia al siguiente nodo.
* `src/ListaReproduccion.java`: Operaciones CRUD, inserción al inicio/final/entre nodos, búsqueda, eliminación con casos borde y simulación de reproducción.
* `src/Main.java`: Menú interactivo por consola y suite de casos de prueba (`opción 10`).

## Casos de Prueba Documentados

| Caso | Escenario / Entrada | Resultado esperado |
| :--- | :--- | :--- |
| **CP-01** | Eliminar o avanzar cuando `cabeza == null` | No lanza excepción; informa lista vacía y retorna `false`. |
| **CP-02** | Agregar 1 canción al inicio y otra al final | `cabeza` y `cola` apuntan a los nodos correspondientes y `tamano == 2`. |
| **CP-03** | Insertar canción entre dos nodos existentes | El nodo anterior enlaza al nuevo y este enlaza al siguiente sin perder referencias. |
| **CP-04** | Buscar por artista o título parcial | Devuelve la lista de coincidencias con su posición exacta (1-based). |
| **CP-05** | Eliminar `cabeza`, un nodo intermedio y `cola` | Se actualizan `cabeza`, `cola` y `actual` según corresponda; `tamano` decrementa. |
| **CP-06** | Eliminar el único elemento de la lista | `cabeza`, `cola` y `actual` quedan en `null` y `tamano == 0`. |