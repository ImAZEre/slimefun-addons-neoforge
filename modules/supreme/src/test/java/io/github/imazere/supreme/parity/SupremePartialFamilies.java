package io.github.imazere.supreme.parity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Groups PARTIAL ids for harness logging (pass 4 family dump). */
public final class SupremePartialFamilies {
    private SupremePartialFamilies() {}

    public static Map<String, List<String>> group(List<SlimefunItemId> partialIds) {
        Map<String, List<String>> families = new TreeMap<>();
        for (SlimefunItemId id : partialIds) {
            String key = familyKey(id.path());
            families.computeIfAbsent(key, k -> new ArrayList<>()).add(id.toString());
        }
        return families;
    }

    public static String format(Map<String, List<String>> families) {
        StringBuilder sb = new StringBuilder("PARTIAL_BY_FAMILY");
        for (var entry : families.entrySet()) {
            sb.append("\n  ").append(entry.getKey()).append(" (").append(entry.getValue().size()).append("):");
            sb.append(" ").append(entry.getValue());
        }
        return sb.toString();
    }

    private static String familyKey(String path) {
        if (path.contains("_")) {
            int last = path.lastIndexOf('_');
            String suffix = path.substring(last + 1);
            if (suffix.matches("^(i|ii|iii|iv|v|vi|vii|viii|ix|\\d+)$")) {
                int prev = path.lastIndexOf('_', last - 1);
                if (prev > 0) {
                    return path.substring(0, prev);
                }
            }
        }
        if (path.startsWith("adamantium_")) {
            return "adamantium_gear";
        }
        if (path.startsWith("aurum_")) {
            return "aurum_gear";
        }
        if (path.startsWith("titanium_")) {
            return "titanium_gear";
        }
        if (path.contains("thornium") || path.matches("(helmet|chestplate|leggings|boots|sword|axe|pickaxe|shovel|bow|shield)_.+")) {
            return "thornium_enchant";
        }
        if (path.contains("mob_tech_collector") || path.equals("mob_tech_collector_machine")) {
            return "mob_tech_collector";
        }
        if (path.contains("mob_collector")) {
            return "mob_collector";
        }
        int us = path.indexOf('_');
        return us > 0 ? path.substring(0, us) : path;
    }
}