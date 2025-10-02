import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        Scanner sc3 = new Scanner(System.in);
        Busqueda busqueda = new Busqueda();

        System.out.println("Elige el algoritmo de busqueda que se desea usar: ");
        System.out.println("1) BFS ");
        System.out.println("2) DFS ");
        System.out.println("3) UCS ");
        System.out.println("4) GBFS ");

        int algoritmo = sc.nextInt();
        String raiz, objetivo;

        switch (algoritmo){
            case 1:
                busqueda.BFS(1,5);
                break;
            case 2:
                busqueda.DFS(1,3);
                break;
            case 3:
                System.out.println("Ingresar nodo raiz: ");
                raiz = sc2.nextLine();
                System.out.println("Ingresar nodo destino: ");
                objetivo = sc3.nextLine();
                busqueda.UCS(raiz,objetivo);
                break;
            case 4:
                System.out.println("Ingresar nodo raiz: ");
                raiz = sc2.nextLine();
                System.out.println("Ingresar nodo destino: ");
                objetivo = sc3.nextLine();
                busqueda.GBFS(raiz,objetivo);
                break;
            default:
                System.out.println("Error, introduce las 4 opciones, por favor ");
        }
    }
}