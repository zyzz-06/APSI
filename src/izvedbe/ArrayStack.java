package izvedbe;

import zbirke.CollectionException;
import zbirke.Stack;

/**
 * Izvedba vmesnika {@link zbirke.Stack} s poljem. Kapaciteta je fiksna, določena ob ustvarjanju objekta.
 * Indeks 0 pri get(i)/set(i, x) je dno sklada.
 * <p>
 * Zahtevnost: push, pop, top, get, set, clear O(1); contains, toString O(n), kjer je n število elementov.
 */
public class ArrayStack<T> implements Stack<T> {
    
    int indeks;
    T[] podatki;
    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        
        indeks = 0;
        podatki = (T[])new Object[capacity];
    }

    // ---- Collection ----

    /** Ali je zbirka prazna? */
    public boolean isEmpty() {
        if (indeks == 0){
                return true;
            }
            return false;
        
    }

    /** Ali je zbirka polna (število elementov je doseglo kapaciteto)? */
    public boolean isFull() {
        if (indeks == podatki.length){
            return true;
        }
        return false;
    }

    /** Vrne število elementov v zbirki. */
    public int count() {
        return indeks;
    }

    /** Izprazni zbirko. */
    public void clear() {
        indeks = 0;
    }

    /** Ali zbirka vsebuje element x (pri slovarju: ključ x)? */
    public boolean contains(T x) {
        for ( int i = 0; i< indeks; i++){
            if (podatki[i].equals(x)){
                return true;
            }
        }
        return false;
    }

    /** Vrne vsebino zbirke kot niz, elementi so ločeni s presledkom (za izpis in razhroščevanje). */
    public String toString() {
        String rez = "";

        for (int i = 0; i < indeks; i++) {
            rez+= podatki[i].toString() + " ";
            };
            
            return rez.trim();
        }
        

    

    // ---- Indexed ----

    /** Vrne element na indeksu i. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public T get(int i) throws CollectionException {
        if ( i < 0 || i >= count()){
            throw new CollectionException("indeks izven območja");
        }
        return podatki[i];
    }

    /** Element na indeksu i zamenja z x. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public void set(int i, T x) throws CollectionException {
        if ( i < 0 || i >= count()){
            throw new CollectionException("indeks izven območja");
        }
        podatki[i] = x;
    }

    // ---- Stack ----

    /** Doda x na vrh sklada. Če je sklad poln, sproži CollectionException. */
    public void push(T x) throws CollectionException {
        if (isFull()){
            throw new CollectionException("Poln sklad");
        }

        podatki[indeks] = x;
        indeks+=1;

    }

    /** Odstrani in vrne vrh sklada. Če je sklad prazen, sproži CollectionException. */
    public T pop() throws CollectionException {
        if (isEmpty()){
            throw new CollectionException("sklad je prazen");
        }
        indeks-=1;
        return podatki[indeks];
        
    }

    /** Vrne vrh sklada brez odstranitve. Če je sklad prazen, sproži CollectionException. */
    public T top() throws CollectionException {
        if (isEmpty()){
            throw new CollectionException("sklad je prazen");
        }
        return podatki[indeks - 1];
    }
}
