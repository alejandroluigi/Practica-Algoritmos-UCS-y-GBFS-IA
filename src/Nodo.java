public class Nodo implements Comparable<Nodo> {
    private String nodo;
    private int valor;

    public Nodo(String letra){
        nodo = letra;
        valor = 0;
    }

    public Nodo(String ruta, int valor2){
        nodo = ruta;
        valor = valor2;

    }

    public String getNodo() {
        return nodo;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nodo+"("+valor+")";
    }

    @Override
    public int compareTo(Nodo otro) {
        // Ordenar por valor (para UCS se ordena por costo acumulado)
        return Integer.compare(this.valor, otro.valor);
    }
}
