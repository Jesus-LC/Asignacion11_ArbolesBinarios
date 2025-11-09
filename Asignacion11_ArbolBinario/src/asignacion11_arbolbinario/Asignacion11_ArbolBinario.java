
package asignacion11_arbolbinario;

import implementaciones.ArbolBinario;
import modelo.Familiar;

public class Asignacion11_ArbolBinario {

  
    public static void main(String[] args) {
        Familiar abuelo = new Familiar("Roberto", 75, "Albañil", true, "Navojoa");
        Familiar padre = new Familiar("Ramon", 51, "Vigilante", false, "Navojoa");
        Familiar madre = new Familiar("Esthela", 48, "Ama de Casa", false, "Navojoa");
        Familiar hijo1 = new Familiar("Ramon", 18, "Estudiante", false, "Navojoa");
        Familiar hijo2 = new Familiar("Dayana", 16, "Estudiante", false, "Navojoa");

        ArbolBinario<Familiar> arbolHijo1 = new ArbolBinario<>(hijo1);
        ArbolBinario<Familiar> arbolHijo2 = new ArbolBinario<>(hijo2);
        ArbolBinario<Familiar> arbolPadres = new ArbolBinario<>(padre, arbolHijo1, arbolHijo2);
        ArbolBinario<Familiar> arbolMadre = new ArbolBinario<>(madre);
        ArbolBinario<Familiar> arbolRaiz = new ArbolBinario<>(abuelo, arbolPadres, arbolMadre);

        System.out.println("Altura del árbol: " + arbolRaiz.getHeight());
        System.out.println("Número de nodos: " + arbolRaiz.getNumberNodes());

        Familiar buscado = new Familiar("Roberto", 0, "", false, "");
        System.out.println("¿Está Roberto en el árbol? " + arbolRaiz.contains(buscado));
    }
    
}
