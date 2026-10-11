package stroj;
import java.util.Scanner;
import zbirke.CollectionException;
import zbirke.Stack;
import izvedbe.ArrayStack;

/** Naloga0 - ogrodje: en glavni sklad, osnovni ukazi. */
public class Engine0 {
    public static final int CAPACITY = 256;

    protected Stack<String> stack;

    public Engine0() {
        stack = new ArrayStack<String>(CAPACITY);
    }

    /** Odstrani vrh sklada in ga pretvori v int. */
    protected int popInt() throws CollectionException {
        return Integer.parseInt(stack.pop());
    }

    /** Prebere in obdela vse simbole iz podanega vhoda. */
    public void run(Scanner sc) throws CollectionException {
        while (sc.hasNext()) process(sc.next());
    }

    /**
     * Obdela en simbol do konca v treh zaporednih korakih: najprej ga morda prestreže način ({@link #intercept}),
     * nato vgrajeni ukaz ({@link #eval}), sicer rezervni korak ({@link #fallback}). Prvi korak, ki simbol uspešno
     * obdela (vrne true), konča metodo; fallback se izvede le, če noben od prejšnjih korakov ni uspel.
     */
    protected void process(String token) throws CollectionException {
        if (intercept(token)) return;
        if (eval(token)) return;
        fallback(token);
    }

    /**
     * Prestreže simbol, ki ga je treba obdelati drugače kot navaden ukaz (npr. komentar ali blok). Vrne true, če je
     * simbol obdelan.
     * <p>
     * Komentarje obdelate tako, da si zapomnite, da ste znotraj komentarja, in izpustite vse simbole do vključno
     * <code>*&#47;</code>. Kasneje boste sem dodali še obdelavo blokov.
     */
    protected boolean intercept(String token) throws CollectionException {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Izvede vgrajeni ukaz z danim imenom cmd, če obstaja. Vrne true, če je bil ukaz prepoznan.
     * <p>
     * Simbol primerjajte z imeni ukazov (npr. s switch). Če se ujema, ukaz izvedite in korak je uspel, sicer ne.
     */
    protected boolean eval(String cmd) throws CollectionException {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Pokliče se, kadar simbol ni bil ne prestrežen ne prepoznan kot vgrajeni ukaz. Če se simbol začne z
     * <code>'</code>, na sklad potisnite preostanek niza, sicer simbol samo potisnite na sklad. Kasneje boste sem
     * dodali še obdelavo funkcij.
     */
    protected void fallback(String token) throws CollectionException {
        // TODO
        throw new UnsupportedOperationException("TODO");
    }
}
