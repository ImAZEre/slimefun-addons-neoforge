#!/usr/bin/env python3
"""Generate GastroUpstreamStationMetadata.java from gastro-upstream-station-recipes.json."""
from __future__ import annotations

import json
from pathlib import Path

JSON = Path(__file__).resolve().parent.parent / "src/test/resources/gastro-upstream-station-recipes.json"
OUT = (
    Path(__file__).resolve().parent.parent
    / "src/main/java/io/github/imazere/gastronomicon/items/GastroUpstreamStationMetadata.java"
)


def tool_list_java(tools: list[str]) -> str:
    if not tools:
        return "List.of()"
    quoted = ", ".join(f'"{t}"' for t in tools)
    return f"List.of({quoted})"


def main() -> None:
    rows = json.loads(JSON.read_text(encoding="utf-8"))
    lines = [
        "package io.github.imazere.gastronomicon.items;",
        "",
        "import java.util.List;",
        "import java.util.Optional;",
        "",
        "import io.github.imazere.gastronomicon.machines.MultiStoveTemperature;",
        "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
        "",
        "/**",
        " * Upstream station tools, heat, and containers per recipe result (generated).",
        " * Regenerate: modules/gastronomicon/scripts/gen_gastro_upstream_station_metadata.py",
        " */",
        "public final class GastroUpstreamStationMetadata {",
        "    private GastroUpstreamStationMetadata() {}",
        "",
        "    public static List<String> toolKeys(SlimefunItemId result) {",
        "        return switch (result.path()) {",
    ]
    for row in rows:
        tools = row.get("tools") or []
        lines.append(f'            case "{row["result"]}" -> {tool_list_java(tools)};')
    lines.append('            default -> List.of();')
    lines.append("        };")
    lines.append("    }")
    lines.append("")
    lines.append("    public static Optional<SlimefunItemId> multiStoveTool(SlimefunItemId result) {")
    lines.append("        for (String key : toolKeys(result)) {")
    lines.append('            if (key.startsWith("gastronomicon:")) {')
    lines.append("                return Optional.of(SlimefunItemId.parse(key));")
    lines.append("            }")
    lines.append("        }")
    lines.append("        return Optional.empty();")
    lines.append("    }")
    lines.append("")
    lines.append("    public static MultiStoveTemperature multiStoveHeat(SlimefunItemId result) {")
    lines.append("        return switch (result.path()) {")
    for row in rows:
        if row["type"] != "gastronomicon:multi_stove":
            continue
        temp = row.get("temperature") or "MEDIUM"
        lines.append(f'            case "{row["result"]}" -> MultiStoveTemperature.{temp};')
    lines.append('            default -> MultiStoveTemperature.MEDIUM;')
    lines.append("        };")
    lines.append("    }")
    lines.append("")
    lines.append("    public static String temperatureName(SlimefunItemId result) {")
    lines.append("        return switch (result.path()) {")
    for row in rows:
        temp = row.get("temperature") or "MEDIUM"
        lines.append(f'            case "{row["result"]}" -> "{temp}";')
    lines.append('            default -> "MEDIUM";')
    lines.append("        };")
    lines.append("    }")
    lines.append("")
    lines.append("    public static Optional<String> containerKey(SlimefunItemId result) {")
    lines.append("        return switch (result.path()) {")
    for row in rows:
        c = row.get("container")
        if c:
            lines.append(f'            case "{row["result"]}" -> Optional.of("{c}");')
    lines.append('            default -> Optional.empty();')
    lines.append("        };")
    lines.append("    }")
    lines.append("")
    lines.append(f"    public static final int UPSTREAM_STATION_ROSTER_SIZE = {len(rows)};")
    lines.append("}")
    lines.append("")
    OUT.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"wrote {OUT}")


if __name__ == "__main__":
    main()