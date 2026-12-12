package de.raindancer.modules.pets.model;

import de.raindancer.core.content.Rarity;
import de.raindancer.core.ui.text.NameStyle;

import java.util.EnumMap;
import java.util.Map;

/** The gradient a pet's name wears until its owner paints it, following its species' place on Core's ladder. */
public final class RarityNames {

    // Presets of RainsCosmetics (Mint, Ocean, Gold, Northern lights) picked to sit on the ladder's own colours.
    private static final Map<Rarity, NameStyle> STYLES = new EnumMap<>(Map.of(
            Rarity.COMMON, NameStyle.NONE,
            Rarity.UNCOMMON, NameStyle.parse("#00b09b,#96c93d"),
            Rarity.RARE, NameStyle.parse("#2193b0,#6dd5ed"),
            Rarity.EPIC, NameStyle.parse("#8e2de2,#ff0080"),
            Rarity.LEGENDARY, NameStyle.parse("#f7971e,#ffd200|bold"),
            Rarity.MYTHIC, NameStyle.parse("#00c9ff,#92fe9d,#a18cd1|bold")));

    private RarityNames() {
    }

    public static NameStyle of(Rarity rarity) {
        return STYLES.get(rarity);
    }

    /** The owner's paint ({@code NameStyle.encode()}), or the rarity's when they chose none. */
    public static NameStyle styleFor(Rarity rarity, String ownPaint) {
        return ownPaint == null || ownPaint.isBlank() ? of(rarity) : NameStyle.parse(ownPaint);
    }
}
