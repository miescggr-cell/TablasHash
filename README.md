# Mini-Buscador de Productos con Duelo de Búsquedas en Java (Tablas Hash)

**Instituto Tecnológico Superior de Xalapa (ITSX)**  
**Ingeniería en Sistemas Computacionales**  
**Asignatura:** Estructura de Datos  
**Proyecto:** Proyecto Integrador — Cierre de Curso (Unidad 6)  
**Docente:** Mtro. Víctor Hugo Vásquez Herrera  
**Alumno:**  González Ramírez Gerardo y Pale Mendoza Alan Cristopher

---

## Descripción del Proyecto

Aplicación de consola desarrollada en **Java** que implementa una **Tabla Hash** desde cero utilizando arreglos tradicionales (`Producto[]`) y resolución de colisiones mediante **Exploración Lineal (*Linear Probing*)**, sin hacer uso de colecciones nativas como `HashMap`, `Hashtable` o `Arrays.binarySearch`.

El sistema carga **10,000 productos** con claves únicas y permite realizar un **duelo de velocidad** en tiempo real midiendo en nanosegundos (`System.nanoTime()`) el rendimiento de:
1. **Búsqueda Secuencial** (O(n))
2. **Búsqueda Binaria** (O(\log n))
3. **Búsqueda en Tabla Hash** (O(1) promedio)

---

## Estructura del Proyecto

```text
├── Producto.java    # Clase modelo con atributos codigo, nombre y precio
├── TablaHash.java   # Implementación de Tabla Hash (función módulo + exploración lineal)
├── Main.java        # Menú interactivo, carga de datos, algoritmos de búsqueda y duelo de tiempos
└── README.md        # Documentación del proyecto
```

---

## Detalles de Implementación

* **Función Hash (Método de División):**
  ```java
  Math.abs(codigo) % TAM
  ```
  Garantiza índices válidos dentro del rango [0, \text{TAM} - 1] evitando desbordamientos negativos.
* **Resolución de Colisiones (Exploración Lineal):**
  Ante una celda ocupada (`tabla[indice] != null`), el algoritmo avanza circularmente mediante `(indice + 1) % TAM` contabilizando cada colisión ocurrida en `totalColisiones`.
* **Control de Saturación:**
  El método `buscar(int codigo)` limita sus iteraciones con `intentos < TAM` para evitar ciclos infinitos en escenarios de alta ocupación.

---

## Compilación y Ejecución

Abre una terminal en la carpeta raíz del proyecto y ejecuta los siguientes comandos:

```bash
# 1. Compilar los archivos fuente
javac Producto.java TablaHash.java Main.java

# 2. Ejecutar el programa principal
java Main
```

---

## Uso del Menú en Consola

Al iniciar el programa se desplegarán las siguientes opciones:

1. **Cargar 10,000 productos de prueba:** Genera los registros con códigos crecientes (`1` hasta `30000`) y los inserta tanto en el arreglo ordenado como en la Tabla Hash.
2. **Ver los primeros 15 productos:** Muestra una muestra de los códigos generados para realizar pruebas.
3. **Buscar producto (Duelo de Velocidad):** Solicita un código (por ejemplo, `30000` o `99999`), muestra el índice hash inicial y compara el tiempo en nanosegundos (`ns`) de los tres métodos.
4. **Ver estadísticas de la Tabla Hash:** Despliega el tamaño del arreglo (`TAM`), total de elementos guardados y total de colisiones registradas.
5. **Salir:** Finaliza la ejecución.

---

## Análisis de Factor de Carga (`TAM = 15013` vs `TAM = 10007`)

* **`TAM = 15013`:** Factor de carga \alpha \approx 0.666 (~66.6 % de ocupación). Existen más de 5,000 espacios libres, manteniendo cadenas de colisión cortas y tiempos de búsqueda cercanos a $O(1)$.
* **`TAM = 10007`:** Factor de carga \alpha \approx 0.999 (~99.9 % de ocupación). Al quedar solo 7 espacios vacíos, se genera agrupamiento primario (*clustering*), incrementando drásticamente las colisiones y los saltos lineales en `insertar()` y `buscar()`.