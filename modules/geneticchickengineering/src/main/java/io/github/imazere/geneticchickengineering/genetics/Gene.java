package io.github.imazere.geneticchickengineering.genetics;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/** Port of upstream {@code net.guizhanss.gcereborn.core.genetics.Gene}. */
public final class Gene {
    private final char[] alleles;

    public Gene(char[] markup) {
        this.alleles = markup.clone();
        Arrays.sort(this.alleles);
    }

    public Gene(char markup, int state) {
        this.alleles = new char[] {markup, markup};
        for (int i = 0; i < 2; i++) {
            if ((state & (i + 1)) == (i + 1)) {
                this.alleles[i] = Character.toUpperCase(this.alleles[i]);
            }
        }
    }

    public int getState() {
        int state = 0;
        for (int i = 0; i < 2; i++) {
            if (Character.isUpperCase(alleles[i])) {
                state += i + 1;
            }
        }
        return state;
    }

    public boolean isDominant() {
        return getState() > 0;
    }

    public char split() {
        int ix = ThreadLocalRandom.current().nextDouble() > 0.5 ? 1 : 0;
        return alleles[ix];
    }

    @Override
    public String toString() {
        return new String(alleles);
    }
}