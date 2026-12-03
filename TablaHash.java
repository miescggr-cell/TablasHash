package Hash;

public class TablaHash {

    // Tamaño primo mayor a 10,000 para que quepan todos con espacio libre.
    // En la defensa en clase, cámbialo a 10007 para observar cómo suben las colisiones.
    private final int TAM = 15013;
    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    public int funcionHash(int codigo) {
        // TODO 1: Calcula el índice usando Math.abs(codigo) % TAM
        return Math.abs(codigo) % TAM;
    }

    public void insertar(Producto p) {
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash está llena.");
            return;
        }

        // TODO 2: Implementa Exploración Lineal
        // 1. Calcula: int indice = funcionHash(p.getCodigo());
        int indice = funcionHash(p.getCodigo());

        // 2. Mientras tabla[indice] != null:
        //    - Suma 1 a totalColisiones
        //    - Avanza circularmente: indice = (indice + 1) % TAM;
        while (tabla[indice] != null) {
            totalColisiones++;
            indice = (indice + 1) % TAM;
        }

        // 3. Guarda el producto: tabla[indice] = p;
        tabla[indice] = p;

        // 4. Suma 1 a totalElementos
        totalElementos++;
    }

    public Producto buscar(int codigo) {
        // TODO 3: Implementa la búsqueda con Exploración Lineal
        // 1. Calcula: int indice = funcionHash(codigo);
        int indice = funcionHash(codigo);

        // 2. Crea un contador: int intentos = 0;
        int intentos = 0;

        // 3. Mientras tabla[indice] != null && intentos < TAM:
        //    - Si tabla[indice].getCodigo() == codigo, retorna tabla[indice]
        //    - Avanza circularmente: indice = (indice + 1) % TAM;
        //    - Suma 1 a intentos
        while (tabla[indice] != null && intentos < TAM) {
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            indice = (indice + 1) % TAM;
            intentos++;
        }

        // 4. Si sale del ciclo, retorna null
        return null;
    }

    public int getTam() {
        return TAM;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }
}