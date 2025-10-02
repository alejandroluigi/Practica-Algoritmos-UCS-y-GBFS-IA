import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LeerCSVConOpenCSV {

    private int[][] matriz;
    private int nodos;

    public LeerCSVConOpenCSV(){
        try{
            //Se pone la ruta del archivo y se guarda el contenido en una variable
            FileReader nombreCSV = new FileReader("C:/Users/alelu/IdeaProjects/Practica 2 algoritmo de busqueda UCS y GBFS IA/src/Data/Grafo.csv");
            CSVParser conPalo = new CSVParserBuilder().withSeparator('|').build();
            CSVReader archivoCSV = new CSVReaderBuilder(nombreCSV).withCSVParser(conPalo).build();

            List<String[]> filas = archivoCSV.readAll();
            nodos = filas.size() - 1;
            matriz = new int[nodos][nodos];

            for (int i = 1; i <= nodos; i++) {
                for (int j = 1; j <= nodos; j++) {
                    matriz[i - 1][j - 1] = Integer.parseInt(filas.get(i)[j]);
                }
            }
        } catch(Exception e){
            System.err.println("Error leyendo el archivo: " + e.getMessage());
        }
    }

    public ArrayList<Integer> getHijos(int padre) {
        ArrayList<Integer> hijos = new ArrayList<>();
        if (padre - 1 >= 0 && padre - 1 < nodos) {
            for (int j = 0; j < nodos; j++) {
                if(matriz[padre - 1][j] > 0){
                    hijos.add(j + 1); // nodos ponderados
                }
            }
        }
        return hijos;
    }

    public ArrayList<Nodo> getHijos2(Nodo padre) {
        ArrayList<Nodo> hijos = new ArrayList<>();

        // Tomar el último carácter de la ruta como nodo actual
        char ultimo = padre.getNodo().charAt(padre.getNodo().length() - 1);
        int indice = ultimo - 'A'; // convertir letra a numero

        if (indice >= 0 && indice < nodos) {
            for (int j = 0; j < nodos; j++) {
                if (matriz[indice][j] > 0) { // hay arista
                    int costo = padre.getValor() + matriz[indice][j]; // costo acumulado
                    String nombreHijo = padre.getNodo() + (char) ('A' + j); // concatenar
                    hijos.add(new Nodo(nombreHijo, costo));
                }
            }
        }
        return hijos;
    }

    public static void main(String[] args){
        FileReader archCSV = null;
        CSVReader csvReader = null;

        try{
            archCSV = new FileReader("C:/Users/alelu/IdeaProjects/Practica 1 Algoritmos de busqueda IA/src/Data/Grafo.csv");
            CSVParser conPalo = new CSVParserBuilder().withSeparator('|').build();
            csvReader = new CSVReaderBuilder(archCSV).withCSVParser(conPalo).build();
            String[] fila = null;
            while((fila = csvReader.readNext()) != null){
                System.out.println(fila[0]+ " | " +fila[1]+ " | " +fila[2]);
            }
        } catch(IOException e){
            System.err.println("Error leyendo el archivo: " + e.getMessage());
        } catch (CsvValidationException e) {
            throw new RuntimeException(e);
        }
    }

    public static double[] obtenerColumnaDesdeCSV(String nombreArchivo, int indiceColumna) {
        List<Double> valores = new ArrayList<>();

        try (CSVReader lector = new CSVReader(new FileReader(nombreArchivo))) {
            String[] fila = lector.readNext(); // Leer encabezado y descartarlo

            while ((fila = lector.readNext()) != null) {
                if (indiceColumna < fila.length) {
                    try {
                        String texto = fila[indiceColumna].replaceAll("[^\\d.-]", "");
                        double valor = Double.parseDouble(texto);
                        valores.add(valor);
                    } catch (NumberFormatException e) {
                        // Ignorar errores de conversión
                    }
                }
            }

        } catch (IOException | CsvValidationException e) {
            System.err.println("Error leyendo el archivo: " + e.getMessage());
        }

        // Convertir lista a arreglo
        double[] resultado = new double[valores.size()];
        for (int i = 0; i < valores.size(); i++) {
            resultado[i] = valores.get(i);
        }

        return resultado;
    }
}
