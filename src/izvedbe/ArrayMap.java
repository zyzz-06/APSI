package izvedbe;

import zbirke.CollectionException;
import zbirke.Map;

/**
 * Izvedba vmesnika {@link zbirke.Map} z dvema vzporednima poljema (ključi in vrednosti) in linearnim iskanjem
 * po ključih. Kapaciteta je fiksna, določena ob ustvarjanju objekta. Vrstni red ključev pri toString ni določen.
 * <p>
 * Zahtevnost: put, get, remove, contains, containsValue, toString O(n); count, clear O(1).
 */
public class ArrayMap<T> implements Map<T> {
    String[] keys;
    T[] values;
    int st_parov;

    @SuppressWarnings("unchecked")
    public ArrayMap(int capacity) {
        keys = new String[capacity];
        values = (T[]) new Object[capacity];
        st_parov = 0;
    }

    // ---- Collection ----

    /** Ali je zbirka prazna? */
    public boolean isEmpty() {
        if (count() == 0) return true;
        return false;
    }

    /** Ali je zbirka polna (število elementov je doseglo kapaciteto)? */
    public boolean isFull() {
        if (keys.length == count()) return true;
        return false;
    }

    /** Vrne število elementov v zbirki. */
    public int count() {
        return st_parov;
    }

    /** Izprazni zbirko. */
    public void clear() {
        st_parov = 0;
    }

    /** Ali zbirka vsebuje element x (pri slovarju: ključ x)? */
    public boolean contains(String x) {
        for (int i = 0; i < keys.length; i++) {
            if (keys[i] == x) return true;
        }
        return false;
    }

    /** Vrne vsebino zbirke kot niz, elementi so ločeni s presledkom (za izpis in razhroščevanje). */
    public String toString() {
        throw new UnsupportedOperationException("TODO");
    }

    // ---- Map ----

    /** Shrani vrednost pod ključem. Če ključ že obstaja, se vrednost prepiše (tudi če je slovar poln). Če je slovar poln in ključa ni, sproži CollectionException. */
    public void put(String key, T value) throws CollectionException {
        throw new UnsupportedOperationException("TODO");
    }

    /** Vrne vrednost, shranjeno pod ključem. Če ključa ni, sproži CollectionException. */
    public T get(String key) throws CollectionException {
        throw new UnsupportedOperationException("TODO");
    }

    /** Odstrani ključ in njegovo vrednost. Če ključa ni, sproži CollectionException. */
    public void remove(String key) throws CollectionException {
        throw new UnsupportedOperationException("TODO");
    }

    /** Ali slovar vsebuje vrednost value? */
    public boolean containsValue(T value) {
        throw new UnsupportedOperationException("TODO");
    }
}
