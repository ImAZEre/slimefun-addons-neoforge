package io.github.imazere.geneticchickengineering.genetics;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

import javax.annotation.Nonnull;

/** Port of upstream {@code net.guizhanss.gcereborn.core.genetics.DNA}. */
public final class Dna {
  private static final char[] ALLELES = new char[] {'b', 'c', 'd', 'f', 's', 'w'};
  private static final int DEFAULT_MAX_MUTATIONS = 2;
  private static final int DEFAULT_MUTATION_RATE = 50;

  private final Gene[] sequence;
  private boolean learned;

  public Dna(int[] state) {
    this.sequence = new Gene[6];
    for (int i = 0; i < 6; i++) {
      this.sequence[i] = new Gene(ALLELES[i], state[i]);
    }
    this.learned = state[6] == 1;
  }

  public Dna(@Nonnull String state) {
    char[] chars = state.toCharArray();
    this.sequence = new Gene[6];
    for (int i = 0; i < 6; i++) {
      this.sequence[i] = new Gene(ALLELES[i], Character.getNumericValue(chars[i]));
    }
    this.learned = Character.getNumericValue(chars[6]) == 1;
  }

  public Dna(int typing) {
    this.sequence = new Gene[6];
    String typeStr = Integer.toBinaryString(typing);
    String padded = String.format("%6s", typeStr).replace(' ', '0');
    for (int i = 0; i < 6; i++) {
      this.sequence[i] = new Gene(ALLELES[i], 3 * (padded.charAt(i) - '0'));
    }
    this.learned = true;
  }

  public Dna(char[] half1, char[] half2) {
    this.sequence = new Gene[6];
    for (int i = 0; i < 6; i++) {
      this.sequence[i] = new Gene(new char[] {half1[i], half2[i]});
    }
    this.learned = false;
  }

  public Dna() {
    this.sequence = new Gene[6];
    int[] mutations =
        ThreadLocalRandom.current().ints(0, 6).distinct().limit(DEFAULT_MAX_MUTATIONS).toArray();
    for (int i = 0; i < 6; i++) {
      char notation = Character.toUpperCase(ALLELES[i]);
      char[] markup = {notation, notation};
      final int z = i;
      boolean isMutated = Arrays.stream(mutations).anyMatch(x -> x == z);
      if (isMutated && ThreadLocalRandom.current().nextInt(100) < DEFAULT_MUTATION_RATE) {
        markup[1] = ALLELES[i];
      }
      this.sequence[i] = new Gene(markup);
    }
    this.learned = false;
  }

  public int[] getState() {
    int[] out = new int[7];
    for (int i = 0; i < 6; i++) {
      out[i] = sequence[i].getState();
    }
    out[6] = learned ? 1 : 0;
    return out;
  }

  public char[] split() {
    char[] out = new char[6];
    for (int i = 0; i < 6; i++) {
      out[i] = sequence[i].split();
    }
    return out;
  }

  public int getTyping() {
    int out = 0;
    for (int i = 5; i >= 0; i--) {
      if (sequence[i].isDominant()) {
        out += (int) Math.pow(2, 5.0 - i);
      }
    }
    return out;
  }

  public int getTier() {
    int out = 0;
    for (int i = 5; i >= 0; i--) {
      if (!sequence[i].isDominant()) {
        out++;
      }
    }
    return out;
  }

  public boolean isKnown() {
    return learned;
  }

  public void learn() {
    learned = true;
  }

  /** Upstream {@code DNA#getStateString()} — 7 digit chars for entity persistent data. */
  public String getStateString() {
    int[] state = getState();
    char[] out = new char[7];
    for (int i = 0; i < 7; i++) {
      out[i] = (char) ('0' + state[i]);
    }
    return new String(out);
  }
}