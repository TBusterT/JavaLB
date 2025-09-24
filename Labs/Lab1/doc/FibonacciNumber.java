package Lab1.doc;

/**
 * Клас для представлення числа Фібоначчі.
 */
public class FibonacciNumber {
    private int index;
    private long value;

    /**
     * Створює число Фібоначчі.
     *
     * @param index номер у послідовності
     * @param value значення числа
     */
    public FibonacciNumber(int index, long value) {
        this.index = index;
        this.value = value;
    }

    /** @return номер у послідовності */
    public int getIndex() {
        return index;
    }

    /** @return значення числа */
    public long getValue() {
        return value;
    }

    /** @return рядкове представлення числа */
    @Override
    public String toString() {
        return "F(" + index + ") = " + value;
    }
}
