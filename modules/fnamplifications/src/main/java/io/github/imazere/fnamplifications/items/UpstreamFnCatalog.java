package io.github.imazere.fnamplifications.items;

/** Upstream FN-FAL Amplifications registerable roster (Bound* ids only; mechanics wired separately). */
public final class UpstreamFnCatalog {
    public static final int ITEM_COUNT =
            UpstreamFnMaterials.ITEM_COUNT + UpstreamFnDeepen.ITEM_COUNT + UpstreamFnResidual.ITEM_COUNT;

  /** NeoForge first-slice ids outside the upstream roster ({@link Materials} + {@link Machines}). */
  public static final int PORT_ONLY_COUNT = 8;

    private UpstreamFnCatalog() {}
}