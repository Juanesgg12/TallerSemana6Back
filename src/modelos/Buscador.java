package modelos;

import java.util.ArrayList;
import java.util.List;

public class Buscador {

    /**
     * Busca un valor objetivo en una matriz y devuelve un arreglo con las posiciones encontradas.
     * @param matriz Matriz donde buscar.
     * @param objetivo Valor que se quiere encontrar.
     * @return Arreglo con posiciones en formato "fila,columna".
     */
    public static String[] buscarElemento(int[][] matriz, int objetivo) {
        List<String> posiciones = new ArrayList<>();

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == objetivo) {
                    posiciones.add(fila + "," + col);
                }
            }
        }

        return posiciones.toArray(new String[0]);
    }
}


