package izvedbe;

import zbirke.CollectionException;
import zbirke.Deque;

/**
 * Izvedba vmesnika {@link zbirke.Deque} s poljem (krožni pomnilnik, kot pri ArrayQueue), le da vstavljanje
 * in odstranjevanje potekata na obeh koncih. Kapaciteta je fiksna, določena ob ustvarjanju objekta.
 * <p>
 * Ker ArrayQueue že implementira polovico funkcionalnosti vmesnika Deque, naj ArrayDeque z dedovanjem razširja
 * ArrayQueue namesto podvajanja kode.
 * <p>
 * Zahtevnost: enqueue, dequeue, front, enqueueFront, dequeueBack, back, get, set, clear O(1);
 * contains, toString O(n).
 */
public class ArrayDeque<T> extends ArrayQueue<T> implements Deque<T> {
    
    public ArrayDeque(int capacity) {
        super(capacity);
    }

    // ---- Collection ----


    /** Doda x na začetek vrste. Če je vrsta polna, sproži CollectionException. */
    public void enqueueFront(T x) throws CollectionException {
        if (isFull()) throw new CollectionException("Polna vrsta");
        if ( front == 0){
            rear+=podatki.length;
            front+=podatki.length;
        }
        front-=1;
        podatki[front % podatki.length] = x;
    }

    /** Odstrani in vrne element s konca vrste. Če je vrsta prazna, sproži CollectionException. */
    public T dequeueBack() throws CollectionException {
        if(isEmpty()) throw new CollectionException("Prazna vrsta");
        rear-=1;
        return podatki[rear % podatki.length];
    }

    /** Vrne element s konca vrste brez odstranitve. Če je vrsta prazna, sproži CollectionException. */
    public T back() throws CollectionException {
        if (isEmpty()) throw new CollectionException("Prazna vrsta");
        int vr = rear -1;
        return podatki[vr % podatki.length];
    }
}
