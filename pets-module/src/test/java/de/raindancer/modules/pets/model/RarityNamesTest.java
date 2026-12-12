package de.raindancer.modules.pets.model;

import de.raindancer.core.content.Rarity;
import de.raindancer.core.ui.text.NameStyle;
import net.kyori.adventure.text.format.TextDecoration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("the name a pet wears before its owner paints it")
class RarityNamesTest {

    @Test
    @DisplayName("every rarity above common has a gradient of the cosmetics presets; common stays plain")
    void gradients() {
        assertThat(RarityNames.of(Rarity.COMMON)).isEqualTo(NameStyle.NONE);
        for (Rarity rarity : Rarity.values()) {
            if (rarity != Rarity.COMMON) {
                assertThat(RarityNames.of(rarity).colours()).as(rarity.title()).hasSizeGreaterThanOrEqualTo(2);
            }
        }
        // the presets' own colours: Gold for legendary, Northern lights for mythic, cyan like the ladder — both bold
        assertThat(RarityNames.of(Rarity.LEGENDARY).encodeColours()).isEqualToIgnoringCase("#f7971e,#ffd200");
        assertThat(RarityNames.of(Rarity.MYTHIC).encodeColours()).isEqualToIgnoringCase("#00c9ff,#92fe9d,#a18cd1");
        assertThat(RarityNames.of(Rarity.LEGENDARY).decorations()).contains(TextDecoration.BOLD);
        assertThat(RarityNames.of(Rarity.MYTHIC).decorations()).contains(TextDecoration.BOLD);
        assertThat(Rarity.values()).extracting(rarity -> RarityNames.of(rarity).encode()).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("its owner's own paint wins over the rarity's")
    void ownPaintWins() {
        assertThat(RarityNames.styleFor(Rarity.MYTHIC, "")).isEqualTo(RarityNames.of(Rarity.MYTHIC));
        assertThat(RarityNames.styleFor(Rarity.MYTHIC, "#ff0000").encode()).isEqualToIgnoringCase("#ff0000");
    }
}
