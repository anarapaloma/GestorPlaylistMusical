# 🎵 Gestor de Playlist Musical (Lista Enlazada Simple en Java)

Aplicación de consola en Java que simula la lista de reproducción de una plataforma de música implementando una **lista enlazada simple** con referencias explícitas a `cabeza`, `cola` y `actual`.

## Estructura del Proyecto

* `src/Cancion.java`: Modelo con `id`, `titulo`, `artista`, `duracionSegundos` y formato `mm:ss`.
* `src/Nodo.java`: Nodo de la lista enlazada simple con referencia al siguiente nodo.
* `src/ListaReproduccion.java`: Operaciones CRUD, inserción al inicio/final/entre nodos, búsqueda, eliminación con casos borde y simulación de reproducción.
* `src/Main.java`: Menú interactivo por consola y suite de casos de prueba (opción `10`).

## Casos de Prueba Documentados

| Caso | Escenario / Entrada | Resultado esperado |
| :--- | :--- | :--- |
| **CP-01** | Eliminar o avanzar cuando `cabeza == null` | No lanza excepción; informa lista vacía y retorna `false`. |
| **CP-02** | Agregar 1 canción al inicio y otra al final | `cabeza` y `cola` apuntan a los nodos correspondientes y `tamanio == 2`. |
| **CP-03** | Insertar canción entre dos nodos existentes | El nodo anterior enlaza al nuevo y este enlaza al siguiente sin perder referencias. |
| **CP-04** | Buscar por artista o título parcial | Devuelve la lista de coincidencias con su posición exacta (1-based). |
| **CP-05** | Eliminar `cabeza`, un nodo intermedio y `cola` | Se actualizan `cabeza`, `cola` y `actual` según corresponda; `tamanio` decrementa. |
| **CP-06** | Eliminar el único elemento de la lista | `cabeza`, `cola` y `actual` quedan en `null` y `tamanio == 0`. |

## Diagramas de Flujo

### 1. Flujo General del Programa (`Main.java`)

```mermaid
flowchart TD
    A([Inicio]) --> B[Inicializar Scanner y ListaReproduccion]
    B --> C[Mostrar menú de opciones 0 a 10]
    C --> D[/Leer opcion/]
    D --> E{¿opcion == 0?}
    E -- Sí --> F([Fin del programa])
    E -- No --> G{Evaluar opcion}
    G -- "1, 2, 3, 4" --> H[Solicitar datos de Cancion e insertar en lista]
    G -- "5" --> I[Buscar por título o artista]
    G -- "6, 7" --> J[Eliminar por ID o título]
    G -- "8" --> K[Avanzar a siguiente canción]
    G -- "9" --> L[Mostrar playlist y duración total]
    G -- "10" --> M[Ejecutar suite de pruebas CP-01 a CP-06]
    G -- "Otra" --> N[Mostrar mensaje de opción inválida]
    H & I & J & K & L & M & N --> C
```

### 2. Agregar al Inicio y al Final (`ListaReproduccion.java`)

```mermaid
flowchart TD
    subgraph AlInicio["agregarAlInicio(cancion)"]
        A1([Inicio]) --> B1[Crear nuevoNodo]
        B1 --> C1{¿cabeza == null?}
        C1 -- Sí --> D1[cabeza = nuevoNodo<br/>cola = nuevoNodo<br/>actual = nuevoNodo]
        C1 -- No --> E1[nuevoNodo.siguiente = cabeza<br/>cabeza = nuevoNodo]
        D1 & E1 --> F1[tamanio++]
        F1 --> G1([Fin])
    end

    subgraph AlFinal["agregarAlFinal(cancion)"]
        A2([Inicio]) --> B2[Crear nuevoNodo]
        B2 --> C2{¿cabeza == null?}
        C2 -- Sí --> D2[cabeza = nuevoNodo<br/>cola = nuevoNodo<br/>actual = nuevoNodo]
        C2 -- No --> E2[cola.siguiente = nuevoNodo<br/>cola = nuevoNodo]
        D2 & E2 --> F2[tamanio++]
        F2 --> G2([Fin])
    end
```

### 3. Insertar Después de una Canción (`insertarDespuesDe`)

```mermaid
flowchart TD
    A([Inicio]) --> B{¿cabeza == null?}
    B -- Sí --> C[/Retornar false: lista vacía/]
    C --> Z([Fin])
    B -- No --> D[aux = cabeza]
    D --> E{¿aux != null?}
    E -- No --> F[/Retornar false: título no encontrado/]
    F --> Z
    E -- Sí --> G{¿aux.dato.titulo == tituloRef?}
    G -- No --> H[aux = aux.siguiente]
    H --> E
    G -- Sí --> I[Crear nuevoNodo<br/>nuevoNodo.siguiente = aux.siguiente<br/>aux.siguiente = nuevoNodo]
    I --> J{¿aux == cola?}
    J -- Sí --> K[cola = nuevoNodo]
    J -- No --> L[Continuar]
    K & L --> M[tamanio++<br/>Retornar true]
    M --> Z
```

### 4. Eliminar por ID o Título (`eliminarPorId` / `eliminarPorTitulo`)

```mermaid
flowchart TD
    A([Inicio]) --> B{¿cabeza == null?}
    B -- Sí --> C[/Retornar false: lista vacía/]
    C --> Z([Fin])
    B -- No --> D{¿Coincide con cabeza?}
    D -- Sí --> E{¿actual == cabeza?}
    E -- Sí --> F[actual = cabeza.siguiente]
    E -- No --> G[Mantener actual]
    F & G --> H[cabeza = cabeza.siguiente<br/>tamanio--]
    H --> I{¿cabeza == null?}
    I -- Sí --> J[cola = null<br/>actual = null]
    I -- No --> K[Continuar]
    J & K --> L[/Retornar true/]
    L --> Z

    D -- No --> M[anterior = cabeza<br/>curr = cabeza.siguiente]
    M --> N{¿curr != null?}
    N -- No --> O[/Retornar false: no encontrado/]
    O --> Z
    N -- Sí --> P{¿Coincide con curr?}
    P -- No --> Q[anterior = curr<br/>curr = curr.siguiente]
    Q --> N
    P -- Sí --> R{¿actual == curr?}
    R -- Sí --> S[actual = curr.siguiente]
    R -- No --> T[Mantener actual]
    S & T --> U[anterior.siguiente = curr.siguiente]
    U --> V{¿curr == cola?}
    V -- Sí --> W[cola = anterior]
    V -- No --> X[Continuar]
    W & X --> Y[tamanio--<br/>Retornar true]
    Y --> Z
```

### 5. Avanzar a la Siguiente Canción (`siguienteCancion`)

```mermaid
flowchart TD
    A([Inicio]) --> B{¿cabeza == null?}
    B -- Sí --> C[/Informar lista vacía y retornar null/]
    C --> Z([Fin])
    B -- No --> D{¿actual == null o actual.siguiente == null?}
    D -- Sí --> E[actual = cabeza]
    D -- No --> F[actual = actual.siguiente]
    E & F --> G[/Retornar actual.dato/]
    G --> Z
```
