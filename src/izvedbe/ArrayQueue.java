package izvedbe;

import zbirke.CollectionException;
import zbirke.Queue;

/**
 * Izvedba vmesnika {@link zbirke.Queue} s poljem (krožni pomnilnik, ring buffer). Kapaciteta je fiksna,
 * določena ob ustvarjanju objekta. Indeks 0 pri get(i)/set(i, x) je trenutni začetek vrste, ne nujno prvi
 * element notranjega polja.
 * <p>
 * Zahtevnost: enqueue, dequeue, front, get, set, clear O(1); contains, toString O(n).
 */
public class ArrayQueue<T> implements Queue<T> {
    int front;
    int rear;
    T[] podatki;

    @SuppressWarnings("unchecked")
    public ArrayQueue(int capacity) {
        front = 0;
        rear = 0;
        podatki = (T[])new Object[capacity];
    }

    // ---- Collection ----

    /** Ali je zbirka prazna? */
    public boolean isEmpty() {
        if (front == rear) return true;
        return false;
    }

    /** Ali je zbirka polna (število elementov je doseglo kapaciteto)? */
    public boolean isFull() {
        if (count() == podatki.length) return true;
        return false;
    }

    /** Vrne število elementov v zbirki. */
    public int count() {
        return rear - front;
    }

    /** Izprazni zbirko. */
    public void clear() {
        front = 0;
        rear = 0;
    }

    /** Ali zbirka vsebuje element x (pri slovarju: ključ x)? */
    public boolean contains(T x) {

        for (int i = 0; i < count(); i++) {
            if (podatki[(i + front) % podatki.length].equals(x)) return true;

        }
        return false;
    }

    /** Vrne vsebino zbirke kot niz, elementi so ločeni s presledkom (za izpis in razhroščevanje). */
    public String toString() {
                String rez = "";

        for (int i = 0; i < count(); i++) {
            rez+= podatki[(i + front) % podatki.length].toString() + " ";
            };
            
            return rez.trim();
        }
    

    // ---- Indexed ----

    /** Vrne element na indeksu i. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public T get(int i) throws CollectionException {
        if (i < 0 || i >= count() ) {
            throw new CollectionException("Napačen indeks");
    }
        return podatki[(i + front) % podatki.length]; 
    }

    /** Element na indeksu i zamenja z x. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public void set(int i, T x) throws CollectionException {
        if (i < 0 || i >= count() ) {
            throw new CollectionException("Napačen indeks");
    }
        podatki[( i + front) % podatki.length] = x;
    }

    // ---- Queue ----

    /** Doda x na konec vrste. Če je vrsta polna, sproži CollectionException. */
    public void enqueue(T x) throws CollectionException {
        if (isFull()) throw new CollectionException("Polna vrsta");
        podatki[rear % podatki.length] = x;
        rear+=1;
   
    }

    /** Odstrani in vrne element z začetka vrste. Če je vrsta prazna, sproži CollectionException. */
    public T dequeue() throws CollectionException {
        if (isEmpty()) throw new CollectionException("Prazna vrsta.");
        int vrni = front % podatki.length;
        front+=1;
        return podatki[vrni];

    }

    /** Vrne element z začetka vrste brez odstranitve. Če je vrsta prazna, sproži CollectionException. */
    public T front() throws CollectionException {
        
        if(isEmpty()) throw new CollectionException("Prazna vrsta");
        return podatki[front  % podatki.length];
    }
}

