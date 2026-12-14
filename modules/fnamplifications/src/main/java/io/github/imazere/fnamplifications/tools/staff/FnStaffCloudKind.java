package io.github.imazere.fnamplifications.tools.staff;

/** Tags {@link net.minecraft.world.entity.AreaEffectCloud} custom names for FN staff clouds. */
public enum FnStaffCloudKind {
    HELL_FIRE("FN_HELL_FIRE"),
    DEEP_FREEZE("FN_DEEP_FREEZE"),
    CONFUSION("FN_CONFUSION"),
    GRAVITY("FN_GRAVITY"),
    FORCE("FN_FORCE"),
    BACKWARD_FORCE("FN_BACKWARD_FORCE"),
    HEALING("FN_HEALING"),
    INVULNERABILITY("FN_INVULNERABILITY");

    private final String tag;

    FnStaffCloudKind(String tag) {
        this.tag = tag;
    }

    public String tag() {
        return tag;
    }

    public static FnStaffCloudKind fromTag(String raw) {
        for (FnStaffCloudKind kind : values()) {
            if (kind.tag.equals(raw)) {
                return kind;
            }
        }
        return null;
    }
}