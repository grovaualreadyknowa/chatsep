package com.grove.chatsep.chat

/**
 * MCC Island Champion's Crown evolution bands.  The representative RGB values
 * come from the Crown Level icon for each band; the actual crowns are often
 * multi-colour gradients, so the UI deliberately uses level ranges as labels.
 */
enum class CrownColor(
    val translationKey: String,
    val rgb: Int,
    private val isCrownLevel: Boolean = true,
    private val glyph: Char? = null
) {
    LEVEL_0_9("chatsep.config.crown_level.0_9", 0x69696A, glyph = '\uE069'),
    LEVEL_10_19("chatsep.config.crown_level.10_19", 0x71719A, glyph = '\uE06C'),
    LEVEL_20_29("chatsep.config.crown_level.20_29", 0x04DB42, glyph = '\uE072'),
    LEVEL_30_39("chatsep.config.crown_level.30_39", 0x269DFF, glyph = '\uE075'),
    LEVEL_40_49("chatsep.config.crown_level.40_49", 0xC039FF, glyph = '\uE078'),
    LEVEL_50_59("chatsep.config.crown_level.50_59", 0xFF8F00, glyph = '\uE07B'),
    LEVEL_60_69("chatsep.config.crown_level.60_69", 0xFF6439, glyph = '\uE07E'),
    LEVEL_70_79("chatsep.config.crown_level.70_79", 0x50CFB0, glyph = '\uE081'),
    LEVEL_80_89("chatsep.config.crown_level.80_89", 0xAAAAFF, glyph = '\uE084'),
    LEVEL_90_99("chatsep.config.crown_level.90_99", 0xFF738F, glyph = '\uE087'),
    LEVEL_100_PLUS("chatsep.config.crown_level.100_plus", 0x8119A1, glyph = '\uE06D'),

    // Retained solely to migrate config files written by the first crown-mute build.
    @Deprecated("Migrated to a crown-level band on load") GRAY("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") GREEN("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") AQUA("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") BLUE("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") PURPLE("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") PINK("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") RED("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") ORANGE("", 0, false),
    @Deprecated("Migrated to a crown-level band on load") YELLOW("", 0, false);

    @Suppress("DEPRECATION")
    fun canonical(): CrownColor = when (this) {
        GRAY -> LEVEL_0_9
        GREEN -> LEVEL_20_29
        AQUA -> LEVEL_70_79
        BLUE -> LEVEL_30_39
        PURPLE -> LEVEL_40_49
        PINK -> LEVEL_90_99
        RED -> LEVEL_60_69
        ORANGE, YELLOW -> LEVEL_50_59
        else -> this
    }

    companion object {
        val crownLevels: List<CrownColor> = entries.filter(CrownColor::isCrownLevel)

        fun fromGlyph(glyph: Char): CrownColor? = crownLevels.firstOrNull { it.glyph == glyph }
    }
}
