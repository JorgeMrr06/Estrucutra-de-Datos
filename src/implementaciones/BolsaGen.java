package implementaciones;

import excepciones.BolsaException;
import java.util.Arrays;
import java.util.Iterator;

/**
 * A generic bag class that stores objects in an array.
 * @param <T> The type of elements in the bag.
 */
public class BolsaGen<T> implements Iterable<T> {
    private T[] elementos;
    private int contador;

    /**
     * Constructs a new BolsaGen with a specified capacity.
     *
     * @param capacidad The initial capacity of the bag.
     * @throws BolsaException if the capacity is negative.
     */
    public BolsaGen(int capacidad) {
        if (capacidad < 0) {
            throw new BolsaException("La capacidad no puede ser negativa.");
        }
        this.elementos = (T[]) new Object[capacidad];
        this.contador = 0;
    }

    /**
     * Adds an element to the bag.
     *
     * @param elemento The element to add.
     * @return true if the element was added successfully, false otherwise.
     */
    public boolean agregar(T elemento) {
        if (contador < elementos.length) {
            elementos[contador] = elemento;
            contador++;
            return true;
        }
        return false;
    }

    /**
     * Removes an element from the bag.
     *
     * @param elemento The element to remove.
     * @return true if the element was removed, false otherwise.
     */
    public boolean quitar(T elemento) {
        for (int i = 0; i < contador; i++) {
            if (elementos[i].equals(elemento)) {
                // Shift elements to fill the gap
                System.arraycopy(elementos, i + 1, elementos, i, contador - 1 - i);
                elementos[--contador] = null; // Clear the last element
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the current number of elements in the bag.
     *
     * @return The size of the bag.
     */
    public int getContador() {
        return contador;
    }
    
    /**
     * Checks if the bag is empty.
     * @return true if the bag is empty, false otherwise.
     */
    public boolean estaVacia() {
        return contador == 0;
    }

    /**
     * Returns an iterator over the elements in the bag.
     *
     * @return An Iterator.
     */
    @Override
    public Iterator<T> iterator() {
        return Arrays.asList(Arrays.copyOf(elementos, contador)).iterator();
    }

    /**
     * Clears all elements from the bag.
     */
    public void vaciar() {
        for(int i = 0; i < contador; i++) {
            elementos[i] = null;
        }
        contador = 0;
    }
}