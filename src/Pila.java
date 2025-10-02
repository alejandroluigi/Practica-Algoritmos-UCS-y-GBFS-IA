public class Pila<T> {
    private int tope;
    private T [] pila;

    public Pila(){
        this.tope = -1;
        this.pila = (T[]) new Object[100];
    }

    public Pila(int tamanio){
        this.tope = -1;
        this.pila = (T[]) new Object[tamanio];
    }

    public T pop(){
        T dato = null;

        if(pilaVacia()){
            System.out.println("SubDesbordamiento");
        }
        dato = pila[tope];
        tope--;
        return dato;
    }

    public void push(T objeto){
        if(pilaLLena()){
            System.out.println("Desbordamiento");
        } else {
            tope++;
            pila[tope] = objeto;
        }
    }
    public boolean pilaLLena(){
        return tope == pila.length-1;
    }

    public boolean pilaVacia(){
        return tope == -1;
    }

    public void contenidoPila(){
        for(int i=tope; i>=0; i--){
            System.out.println("|"+pila[i]+"|");
        }
        System.out.println("LIFO");
    }
}
