import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Busqueda {

    private LeerCSVConOpenCSV grafo;

    public Busqueda(){
        grafo = new LeerCSVConOpenCSV();
    }

    public void UCS(String raiz, String objetivo){
        boolean salir = true;
        PriorityQueue<Nodo> colaP = new PriorityQueue<>(); //Se crea la cola de prioridad
        ArrayList visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)
        colaP.add(new Nodo(raiz));

        while(!colaP.isEmpty() && salir){

            //Mostrar contenido de la cola y de la lista de visitados (closed) al inicio
            mostrarColaPrioridad(colaP);
            mostrarVisitados(visitados);

            Nodo nodo = colaP.remove();

            if(!visitados.contains(nodo.getNodo().charAt(nodo.getNodo().length()-1))){
                visitados.add(nodo.getNodo().charAt(nodo.getNodo().length()-1));
                if(objetivo.equals(String.valueOf(nodo.getNodo().charAt(nodo.getNodo().length()-1)))){
                    salir=false;
                }
                ArrayList<Nodo> hijos = grafo.getHijos2(nodo);

                // Se meten en orden de menor a mayor
                for (Nodo hijo : hijos) {
                    //Sacar el ultima hijo de la ruta
                    char ultimoHijo = hijo.getNodo().charAt(hijo.getNodo().length()-1);
                    if(!visitados.contains(ultimoHijo)){
                        colaP.add(hijo);
                    }
                }
            }
        }
        mostrarColaPrioridad(colaP);
        mostrarVisitados(visitados);
    }

    public void GBFS(String raiz, String objetivo){
        boolean salir = true;

        //Tabla heuristicas
        ArrayList<Nodo> heuristica = new ArrayList();
        heuristica.add(new Nodo("A",12));
        heuristica.add(new Nodo("B",7));
        heuristica.add(new Nodo("C",4));
        heuristica.add(new Nodo("D",6));
        heuristica.add(new Nodo("E",3));
        heuristica.add(new Nodo("F",2));
        heuristica.add(new Nodo("G",0));

        PriorityQueue<Nodo> open = new PriorityQueue<>(); //Se crea la cola de prioridad
        ArrayList visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)

        int raizH = getHeuristica(raiz, heuristica);
        open.add(new Nodo(raiz,raizH));

        while(salir){

            //Mostrar contenido de la lista de no visitados y de la lista de visitados (closed) al inicio
            mostrarNoVisitados(open);
            mostrarVisitados(visitados);

            Nodo nodo = open.remove();
            char actual = nodo.getNodo().charAt(nodo.getNodo().length()-1);

            //Quitar el resto de la lista Open, despues de sacar uno (menor costo) a open anteriormente
            while(!open.isEmpty()){
                open.remove();
            }

            if(!visitados.contains(actual)){
                visitados.add(actual);

                if(objetivo.equals(String.valueOf(actual))){
                    salir=false;
                }

                ArrayList<Nodo> hijos = grafo.getHijos2(nodo);

                // Se meten en orden de menor a mayor
                for (Nodo hijo : hijos) {
                    //Sacar el ultima hijo de la ruta
                    char ultimoHijo = hijo.getNodo().charAt(hijo.getNodo().length()-1);
                    if(!visitados.contains(ultimoHijo)){
                        // Asignar heurística en el open
                        int h = getHeuristica(String.valueOf(ultimoHijo), heuristica);
                        open.add(new Nodo(String.valueOf(ultimoHijo), h));
                    }
                }
            }
        }
        mostrarNoVisitados(open);
        mostrarVisitados(visitados);
    }


    //Metodo del algoritmo de busqueda a profundidad
    public void DFS(int raiz, int objetivo){
        boolean salir = true;
        Pila<Integer> pila = new Pila<>(); //Se crea la pila
        ArrayList<Integer> visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)
        pila.push(raiz);

        while(!pila.pilaVacia() && salir){
            //Mostrar contenido de la pila y de la lista de visitados (closed)
            pila.contenidoPila();
            mostrarVisitados(visitados);

            int nodo = pila.pop();

            visitados.add(nodo);
            if(nodo==objetivo){
                salir=false;
            }
            ArrayList<Integer> hijos = grafo.getHijos(nodo);
            // Se meten en orden de menor a mayor
            for (int i = 0; i <=hijos.size()-1; i++){
                pila.push(hijos.get(i));
            }
        }
        pila.contenidoPila();
        mostrarVisitados(visitados);
    }

    //Metodo del algoritmo de busqueda anchura
    public void BFS(int raiz, int objetivo){
        boolean salir = true;
        Queue<Integer> cola = new LinkedList<>(); //Se crea la cola
        ArrayList visitados = new ArrayList<>(); //Se crea la lista de visitados (closed)
        cola.add(raiz);

        while(!cola.isEmpty() && salir){
            //Mostrar contenido de la cola y de la lista de visitados (closed) al inicio
            mostrarFIFO(cola);
            mostrarVisitados(visitados);
            int nodo = cola.remove();

            if(!visitados.contains(nodo)){
                visitados.add(nodo);
                if(nodo==objetivo){
                    salir=false;
                }

                ArrayList<Integer> hijos = grafo.getHijos(nodo);
                // Se meten en orden de menor a mayor
                for (int i = 0; i<=hijos.size()-1; i++){
                    // Solo encolamos si no está visitado ni ya en cola
                    if (!visitados.contains(hijos) && !cola.contains(hijos)) {
                        cola.add(hijos.get(i));
                    }
                }
            }
        }
        mostrarFIFO(cola);
        mostrarVisitados(visitados);
    }

    public void mostrarVisitados(ArrayList<Integer> visitados){
        System.out.print("Visitados = [");
        for(int i=0; i<visitados.size(); i++){
            System.out.print(visitados.get(i)+",");
        }
        System.out.println("]");
        System.out.println();
    }

    public void mostrarNoVisitados(PriorityQueue<Nodo> open){
        PriorityQueue<Object> colaCopia = new PriorityQueue<>(open);
        ArrayList<Nodo> lista = new ArrayList<>();

        if(colaCopia.isEmpty()){
            System.out.print("Open = [");
        } else {
            while(!colaCopia.isEmpty()){
                lista.add((Nodo) colaCopia.poll());
            }

            // Imprimir en orden inverso (mayor → menor)
            System.out.print("Open = [");
            for(int i = lista.size() - 1; i >= 0; i--){
                System.out.print(lista.get(i) +", ");
            }
        }
        System.out.println("]");
    }

    public void mostrarFIFO(Queue cola){
        if(cola.isEmpty()){
            System.out.println("| |");
        } else {

            for (Object elem : cola) {
                System.out.print("|"+elem+"|");
                System.out.println();
            }
        }
        System.out.println("FIFO");
    }

    public void mostrarColaPrioridad(PriorityQueue<Nodo> colaP){
        PriorityQueue<Object> colaCopia = new PriorityQueue<>(colaP);
        ArrayList<Nodo> lista = new ArrayList<>();

        if(colaCopia.isEmpty()){
            System.out.println("| |");
        } else {
            while(!colaCopia.isEmpty()){
                lista.add((Nodo) colaCopia.poll());
            }

            // Imprimir en orden inverso (mayor → menor)
            for(int i = lista.size() - 1; i >= 0; i--){
                System.out.print("|" + lista.get(i) + "|");
                System.out.println();
            }
        }
        System.out.println("Cola Prioridad");
    }

    // Método para buscar heurística
    private int getHeuristica(String nodo, ArrayList<Nodo> heuristica){
        for(Nodo n : heuristica){
            if(n.getNodo().equals(nodo)){
                return n.getValor();
            }
        }
        return Integer.MAX_VALUE; // si no lo encuentra
    }
}
