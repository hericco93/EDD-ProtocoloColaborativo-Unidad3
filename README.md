# Sistema de Atencion en un Centro de Servicios (Caso 21)

## 1. Nombre de la actividad
**Actividad 1 - Unidad III (Protocolo Individual):** Diseno de un sistema de gestion utilizando Java Collections Framework.
**Asignatura:** Estructuras de Datos - Ingenieria de Software (Universidad de Cartagena).

## 2. Descripcion breve del problema
Aplicacion de consola en Java que administra el flujo de atencion presencial de un centro de servicios mediante ArrayList, HashSet, HashMap, TreeSet y PriorityQueue.

## 3. Version de Java utilizada
* **Java SE 27** (compatible con JDK >= 11).
* **IDE:** IntelliJ IDEA.

## 4. Instrucciones para compilar y ejecutar
1. Clonar: `git clone https://github.com/hericco93/EDD-ProtocoloColaborativo-Unidad3.git`
2. Abrir en IntelliJ IDEA, marcar `src/main/java` como **Sources Root** y ejecutar `Main.java`.

## 5. Colecciones principales utilizadas
* `ArrayList<Turno>`: Historial general en orden de llegada.
* `HashSet<String>`: Catalogo unico de tipos de servicio sin duplicados.
* `HashMap<String, Turno>`: Busqueda, modificacion y eliminacion rapida por codigo.
* `TreeSet<Turno>`: Listado ordenado ascendentemente por codigo (`Comparable`).
* `PriorityQueue<Turno>`: Atencion prioritaria mediante `ComparadorPrioridadTurno`.
