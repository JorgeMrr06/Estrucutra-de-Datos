package implementaciones;

import excepciones.BolsaException;
import java.util.Iterator;

/**
 * A generic bag for numbers, extending BolsaGen.
 * This class has a bounded type parameter to only accept Number types.
 * @param <T> The type of number elements, must be a subclass of Number.
 */
public class BolsaGenNum<T extends Number> extends BolsaGen<T> {

    /**
     * Constructs a new BolsaGenNum with a specified capacity.
     *
     * @param capacidad The initial capacity of the bag.
     */
    public BolsaGenNum(int capacidad) {
        super(capacidad);
    }

    /**
     * Calculates the sum of all numeric elements in the bag.
     *
     * @return The sum as a double.
     * @throws BolsaException if the bag is empty.
     */
    public double suma() {
        if (estaVacia()) {
            throw new BolsaException("La bolsa está vacía, no se puede calcular la suma.");
        }
        double total = 0.0;
        for (T elemento : this) {
            total += elemento.doubleValue();
        }
        return total;
    }

    /**
     * Calculates the average of all numeric elements in the bag.
     *
     * @return The average as a double.
     * @throws BolsaException if the bag is empty.
     */
    public double promedio() {
        if (estaVacia()) {
            throw new BolsaException("La bolsa está vacía, no se puede calcular el promedio.");
        }
        return suma() / getContador();
    }

    /**
     * Counts the number of elements in the bag that are greater than the average.
     *
     * @return The count of elements greater than the average.
     * @throws BolsaException if the bag is empty.
     */
    public int mayores() {
        if (estaVacia()) {
            throw new BolsaException("La bolsa está vacía, no se puede calcular los mayores.");
        }
        double promedio = promedio();
        int count = 0;
        for (T elemento : this) {
            if (elemento.doubleValue() > promedio) {
                count++;
            }
        }
        return count;
    }
}