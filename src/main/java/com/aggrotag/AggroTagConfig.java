package com.aggrotag;

import java.awt.Color;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;
import net.runelite.client.config.Keybind;

@ConfigGroup("aggrotag")
public interface AggroTagConfig extends Config {

    // ── TOP LEVEL ITEMS (NO SECTION) ───────────────────────────────────────────

    @ConfigItem(keyName = "aggroNameColor", name = "Aggro Tag Color", description = "Color of the name tag for NPCs that would attack you on approach.", position = 1)
    default Color aggroNameColor() {
        return new Color(255, 60, 60, 230);
    }

    @ConfigItem(keyName = "targetingNameColor", name = "Targeting-You Color", description = "<html>Color of the name tag when an NPC is actively targeting/chasing you right now.<br>Lets you distinguish 'will attack' from 'already chasing'.</html>", position = 2)
    default Color targetingNameColor() {
        return new Color(255, 140, 0, 255);
    }

    @ConfigItem(keyName = "hideAggro", name = "Hide Aggro Tag", description = "<html>When enabled, hides the aggro name tag (or square marker) <br>for NPCs that are aggressive but not currently targeting you. <br>Max hit and other overlays are unaffected.</html>", position = 3)
    default boolean hideAggro() {
        return false;
    }

    @ConfigItem(keyName = "hideTargeting", name = "Hide Targeting-You Tag", description = "<html>When enabled, hides the targeting-you name tag (or square marker) <br>for NPCs that are actively targeting/chasing you. <br>Max hit and other overlays are unaffected.</html>", position = 4)
    default boolean hideTargeting() {
        return false;
    }

    @ConfigItem(keyName = "preventTagOverlap", name = "Prevent Tag Overlap", description = "When enabled, NPC tags will physically bump into each other and float apart so they don't overlap.", position = 5)
    default boolean preventTagOverlap() {
        return true;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "baseOpacity", name = "Base Tag Opacity %", description = "General opacity for all active tags. 0 = fully invisible, 100 = full brightness. Default 100.", position = 6)
    default int baseOpacity() {
        return 100;
    }

    @Range(min = -500, max = 500)
    @ConfigItem(keyName = "tagVerticalOffset", name = "Vertical Position Shift", description = "Shift the entire tag layout up (negative) or down (positive) on your screen.", position = 7)
    default int tagVerticalOffset() {
        return 0;
    }

    @Range(min = -500, max = 500)
    @ConfigItem(keyName = "tagHorizontalOffset", name = "Horizontal Position Shift", description = "Shift the entire tag layout left (negative) or right (positive) on your screen.", position = 8)
    default int tagHorizontalOffset() {
        return 0;
    }

    @ConfigItem(keyName = "dimInSingleCombat", name = "Dim Others in Single Combat", description = "<html>In single-combat zones, when you are already fighting an NPC,<br>all other aggressive NPC tags are dimmed — they cannot attack you<br>while your combat slot is occupied. Tags return to full brightness<br>the moment your target dies. Has no effect in multi-combat areas.</html>", position = 9)
    default boolean dimInSingleCombat() {
        return true;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "dimmedOpacity", name = "Dim In-Combat Tags %", description = "<html>How transparent dimmed (when engaged in single combat) NPC tags appear. <br>0 = fully invisible, 100 = full brightness. Default 25.</html>", position = 10)
    default int dimmedOpacity() {
        return 25;
    }

    @ConfigItem(keyName = "slayerWarnings", name = "Slayer Warnings!", description = "<html>Shows missing slayer equipment icons with a <b><font color='#ff361fff'>RED</font></b> cancel sign<br>on tagged slayer monsters when you are on-task but not wearing<br>the required protection (e.g., Earmuffs for Banshees).</html>", position = 11)
    default boolean slayerWarnings() {
        return true;
    }

    @ConfigItem(keyName = "onlyTagSlayer", name = "Only Tag Slayer", description = "When enabled, ONLY NPCs that are your current Slayer task will be tagged.<br>All other NPCs will be ignored by the plugin.", position = 12)
    default boolean onlyTagSlayer() {
        return false;
    }

    @ConfigItem(keyName = "onlyTagBosses", name = "Only Tag Bosses", description = "When enabled, ONLY bosses will be tagged.<br>All other NPCs will be ignored by the plugin.", position = 13)
    default boolean onlyTagBosses() {
        return false;
    }

    @Range(min = 0, max = 2000)
    @ConfigItem(keyName = "excludeNpcsAboveLevel", name = "Exclude NPCs > Lvl", description = "Ignore NPCs with a combat level greater than this value. Set to 0 to disable.", position = 14)
    default int excludeNpcsAboveLevel() {
        return 0;
    }

    @Range(min = 0, max = 2000)
    @ConfigItem(keyName = "excludeNpcsBelowLevel", name = "Exclude NPCs < Lvl", description = "Ignore NPCs with a combat level lower than this value, including NPCs without a combat level. Set to 0 to disable.", position = 15)
    default int excludeNpcsBelowLevel() {
        return 0;
    }

    @Range(min = 0, max = 500)
    @ConfigItem(keyName = "excludeNpcsAboveMaxHit", name = "Exclude NPCs > Max Hit", description = "Ignore NPCs whose max hit is greater than this value. Set to 0 to disable.", position = 16)
    default int excludeNpcsAboveMaxHit() {
        return 0;
    }

    @Range(min = 0, max = 500)
    @ConfigItem(keyName = "excludeNpcsBelowMaxHit", name = "Exclude NPCs < Max Hit", description = "<html>Ignore NPCs whose max hit is lower than this value, including NPCs whose max hit<br>is not in the bundled wiki dataset. Set to 0 to disable.</html>", position = 17)
    default int excludeNpcsBelowMaxHit() {
        return 0;
    }

    // ── SECTIONS ───────────────────────────────────────────────────────────────

    @ConfigSection(name = "Max Hit", description = "Settings for displaying NPC max hits", position = 18, closedByDefault = true)
    String maxHitSection = "maxHitSection";

    @ConfigSection(name = "Square Marker", description = "Replace NPC names with a customizable square marker", position = 20, closedByDefault = true)
    String squareMarkerSection = "squareMarkerSection";

    @ConfigSection(name = "Aggression Radius", description = "Settings for visualizing the attack range of aggressive NPCs", position = 30, closedByDefault = true)
    String radiusSection = "radiusSection";

    @ConfigSection(name = "NPC Outline", description = "Settings for drawing an outline around aggressive NPCs", position = 25, closedByDefault = true)
    String npcOutlineSection = "npcOutlineSection";

    @ConfigSection(name = "NPC Tile", description = "Settings for highlighting the tiles under aggressive NPCs, alongside or instead of the outline", position = 26, closedByDefault = true)
    String npcTileSection = "npcTileSection";

    @ConfigSection(name = "NPC ID & Level", description = "Options for showing NPC IDs and Combat Levels on tags", position = 50, closedByDefault = true)
    String npcIdSection = "npcIdSection";

    @ConfigSection(name = "Edge Cases", description = "Toggle tracking of specific situational aggression rules", position = 40, closedByDefault = true)
    String edgeCasesSection = "edgeCasesSection";

    // ── MAX HIT ────────────────────────────────────────────────────────────────

    @ConfigItem(keyName = "showAggroMaxHit", name = "Show Aggro Max Hit", description = "Displays the NPC's max hit for aggressive NPCs that are not currently targeting you.", position = 1, section = maxHitSection)
    default boolean showAggroMaxHit() {
        return true;
    }

    @ConfigItem(keyName = "showTargetingMaxHit", name = "Show Targeting-You Max Hit", description = "Displays the NPC's max hit for NPCs that are actively targeting/chasing you.", position = 2, section = maxHitSection)
    default boolean showTargetingMaxHit() {
        return true;
    }

    @ConfigItem(keyName = "showAllMaxHits", name = "Show All Max Hits", description = "Displays the max hit for ALL NPCs, including passive ones.", position = 3, section = maxHitSection)
    default boolean showAllMaxHits() {
        return false;
    }

    @ConfigItem(keyName = "maxHitBaseColor", name = "Max Hit Color", description = "The color of the max hit number. Ignored while 'Color Max Hit by Attack Style' is enabled.", position = 4, section = maxHitSection)
    default Color maxHitBaseColor() {
        return Color.WHITE;
    }

    @ConfigItem(keyName = "colorByAttackStyle", name = "Color Max Hit by Attack Style", description = "<html>When enabled, overwrites the Max Hit Color with a separate colored number per attack style:<br>&nbsp;&nbsp;<b><font color='#ffe550ff'>Yellow</font></b> = Melee &nbsp;<b><font color='#3CFF64'>Green</font></b> = Ranged &nbsp;<b><font color='#6496FF'>Blue</font></b> = Magic<br>Falls back to the Max Hit Color if the attack style is unknown.</html>", position = 5, section = maxHitSection)
    default boolean colorByAttackStyle() {
        return true;
    }

    @ConfigItem(keyName = "showHpPercent", name = "Show Max Hit as % of HP", description = "<html>Appends the max hit as a percentage of your current Hitpoints, e.g. [15 \u00b7 25%]. <br>Values over 100% mean the NPC can theoretically one-shot you.</html>", position = 6, section = maxHitSection)
    default boolean showHpPercent() {
        return false;
    }

    @Range(min = 0, max = 5)
    @ConfigItem(keyName = "hpPercentSizeIncrease", name = "Base HP % Size Increase", description = "Increase the font size of the % number.", position = 7, section = maxHitSection)
    default int hpPercentSizeIncrease() {
        return 0;
    }

    @ConfigItem(keyName = "colorHpNumber", name = "Custom HP # Colors", description = "<html>When enabled, overrides both the Max Hit Color and the 'Color Max Hit by Attack Style' coloring<br>and instead colors the max hit number using your threshold colors below.<br>Requires thresholds to be configured.</html>", position = 8, section = maxHitSection)
    default boolean colorHpNumber() {
        return true;
    }

    @ConfigItem(keyName = "colorHpPercent", name = "Custom HP % Colors", description = "Color the % text based on danger level.", position = 9, section = maxHitSection)
    default boolean colorHpPercent() {
        return true;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "hpPercentThreshold1", name = "HP % Threshold 1", description = "First threshold for HP percentage coloring (e.g. 50).", position = 10, section = maxHitSection)
    default int hpPercentThreshold1() {
        return 50;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "hpPercentThreshold2", name = "HP % Threshold 2", description = "Second threshold for HP percentage coloring (e.g. 100).", position = 11, section = maxHitSection)
    default int hpPercentThreshold2() {
        return 100;
    }

    @ConfigItem(keyName = "colorHpPercent50", name = "Threshold 1 Color", description = "Color when the max hit is > Threshold 1 of your current HP.", position = 12, section = maxHitSection)
    default Color colorHpPercent50() {
        return new Color(39, 232, 163);
    }

    @ConfigItem(keyName = "colorHpPercent100", name = "Threshold 2 Color", description = "Color when the max hit is > Threshold 2 of your current HP.", position = 13, section = maxHitSection)
    default Color colorHpPercent100() {
        return new Color(240, 25, 195);
    }

    @Range(min = 0, max = 10)
    @ConfigItem(keyName = "hpPercentSizeIncrease50", name = "Threshold 1 Size Increase", description = "Additional font size increase when max hit is > Threshold 1.", position = 14, section = maxHitSection)
    default int hpPercentSizeIncrease50() {
        return 4;
    }

    @Range(min = 0, max = 10)
    @ConfigItem(keyName = "hpPercentSizeIncrease100", name = "Threshold 2 Size Increase", description = "Additional font size increase when max hit is > Threshold 2.", position = 15, section = maxHitSection)
    default int hpPercentSizeIncrease100() {
        return 9;
    }

    // ── SQUARE MARKER ──────────────────────────────────────────────────────────

    @ConfigItem(keyName = "useSquareMarker", name = "Use Square Marker", description = "Replace the NPC name text with a simple square marker.", position = 1, section = squareMarkerSection)
    default boolean useSquareMarker() {
        return false;
    }

    @ConfigItem(keyName = "squareMarkerColor", name = "Square Color", description = "The inner fill color of the square marker.", position = 2, section = squareMarkerSection)
    default Color squareMarkerColor() {
        return new Color(255, 60, 60, 230);
    }

    @ConfigItem(keyName = "squareMarkerTargetColor", name = "Targeting-You Color", description = "The inner fill color of the square marker when the NPC is targeting you.", position = 3, section = squareMarkerSection)
    default Color squareMarkerTargetColor() {
        return new Color(255, 140, 0, 255);
    }

    @ConfigItem(keyName = "squareOutlineColor", name = "Outline Color", description = "The border outline color of the square marker.", position = 4, section = squareMarkerSection)
    default Color squareOutlineColor() {
        return Color.BLACK;
    }

    @Range(min = 1, max = 50)
    @ConfigItem(keyName = "squareSize", name = "Square Size", description = "The width and height of the square marker.", position = 5, section = squareMarkerSection)
    default int squareSize() {
        return 4;
    }

    @Range(min = 0, max = 10)
    @ConfigItem(keyName = "squareOutlineSize", name = "Outline Thickness", description = "The thickness of the square's outline.", position = 6, section = squareMarkerSection)
    default int squareOutlineSize() {
        return 0;
    }

    // ── NPC OUTLINE ────────────────────────────────────────────────────────────

    @ConfigItem(keyName = "npcOutlineAggressive", name = "Outline Aggressive NPCs", description = "Draw an outline around aggressive NPCs that are not currently targeting you.", position = 1, section = npcOutlineSection)
    default boolean npcOutlineAggressive() {
        return true;
    }

    @ConfigItem(keyName = "npcOutlineTargeting", name = "Outline Targeting-You NPCs", description = "Draw an outline around NPCs that are actively targeting/chasing you.", position = 2, section = npcOutlineSection)
    default boolean npcOutlineTargeting() {
        return true;
    }

    @ConfigItem(keyName = "npcOutlineAggroColor", name = "Outline Aggro Color", description = "Color of the outline for NPCs that would attack you on approach.", position = 3, section = npcOutlineSection)
    default Color npcOutlineAggroColor() {
        return new Color(255, 60, 60, 230);
    }

    @ConfigItem(keyName = "npcOutlineTargetingYouColor", name = "Outline Targeting-You Color", description = "Color of the outline when an NPC is actively targeting/chasing you right now.", position = 4, section = npcOutlineSection)
    default Color npcOutlineTargetingYouColor() {
        return new Color(255, 140, 0, 255);
    }

    @Range(min = 1, max = 50)
    @ConfigItem(keyName = "npcOutlineWidth", name = "Outline Width", description = "Width of the NPC outline.", position = 5, section = npcOutlineSection)
    default int npcOutlineWidth() {
        return 1;
    }

    @Range(min = 0, max = 50)
    @ConfigItem(keyName = "npcOutlineFeather", name = "Outline Feather", description = "How much to feather/blur the NPC outline.", position = 6, section = npcOutlineSection)
    default int npcOutlineFeather() {
        return 3;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "npcOutlineOpacity", name = "Outline Opacity", description = "Adjust the opacity of the NPC outline (0 is fully transparent, 100 is fully opaque).", position = 7, section = npcOutlineSection)
    default int npcOutlineOpacity() {
        return 100;
    }

    // ── NPC TILE ───────────────────────────────────────────────────────────────

    @ConfigItem(keyName = "npcTileAggressive", name = "Tile Aggressive NPCs", description = "Highlight the tiles under aggressive NPCs that are not currently targeting you.", position = 1, section = npcTileSection)
    default boolean npcTileAggressive() {
        return false;
    }

    @ConfigItem(keyName = "npcTileTargeting", name = "Tile Targeting-You NPCs", description = "Highlight the tiles under NPCs that are actively targeting/chasing you.", position = 2, section = npcTileSection)
    default boolean npcTileTargeting() {
        return false;
    }

    @ConfigItem(keyName = "npcTileAggroColor", name = "Tile Aggro Color", description = "Color of the tile for NPCs that would attack you on approach.", position = 3, section = npcTileSection)
    default Color npcTileAggroColor() {
        return new Color(255, 60, 60, 230);
    }

    @ConfigItem(keyName = "npcTileTargetingYouColor", name = "Tile Targeting-You Color", description = "Color of the tile when an NPC is actively targeting/chasing you right now.", position = 4, section = npcTileSection)
    default Color npcTileTargetingYouColor() {
        return new Color(255, 140, 0, 255);
    }

    @ConfigItem(keyName = "npcTileTrueTile", name = "Snap to True Tile", description = "<html>Draws the tile on the server's strict grid (True Tile), covering the tiles<br>the NPC actually occupies, rather than gliding smoothly with its animation.<br>Large NPCs (e.g. a 2x2 Demonic gorilla) get their whole footprint highlighted either way.</html>", position = 5, section = npcTileSection)
    default boolean npcTileTrueTile() {
        return true;
    }

    @Range(min = 1, max = 10)
    @ConfigItem(keyName = "npcTileBorderWidth", name = "Tile Border Width", description = "Width of the tile's border.", position = 6, section = npcTileSection)
    default int npcTileBorderWidth() {
        return 2;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "npcTileBorderOpacity", name = "Tile Border Opacity", description = "Adjust the opacity of the tile's border (0 is fully transparent, 100 is fully opaque).", position = 7, section = npcTileSection)
    default int npcTileBorderOpacity() {
        return 100;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "npcTileFillOpacity", name = "Tile Fill Opacity", description = "Adjust the opacity of the tile's fill (0 is fully transparent, 100 is fully opaque).", position = 8, section = npcTileSection)
    default int npcTileFillOpacity() {
        return 10;
    }

    // ── AGGRESSION RADIUS ──────────────────────────────────────────────────────

    @ConfigItem(keyName = "disableAggroRadius", name = "Disable Aggression Radius", description = "When enabled, disables the overlay display of the aggression radius entirely.", position = 0, section = radiusSection)
    default boolean disableAggroRadius() {
        return false;
    }

    @ConfigItem(keyName = "radiusHotkey", name = "Show All Hotkey", description = "Press and hold this key to show the aggression radius of all aggressive NPCs.", position = 1, section = radiusSection)
    default Keybind radiusHotkey() {
        return Keybind.CTRL;
    }

    @ConfigItem(keyName = "radiusToggle", name = "Toggle (Instead of Hold)", description = "When enabled, pressing the hotkey toggles the radius on and off rather than requiring you to hold it.", position = 2, section = radiusSection)
    default boolean radiusToggle() {
        return true;
    }

    @ConfigItem(keyName = "hoverRadius", name = "Show on Mouse Hover", description = "Show the aggression radius when you hover your mouse over an aggressive NPC.", position = 3, section = radiusSection)
    default boolean hoverRadius() {
        return false;
    }

    @ConfigItem(keyName = "autoRadius", name = "Check For NPC Radius Automatically", description = "<html>When enabled, the plugin uses hard-coded NPC aggression ranges<br>sourced from the OSRS Wiki (e.g. Kurask 2-tile, DKs 7-tile, etc.).<br>NPCs without a hard-coded range default to 5 tiles.<br><br>When disabled, every NPC uses the manual Aggression Radius slider below.</html>", position = 4, section = radiusSection)
    default boolean autoRadius() {
        return true;
    }

    @Range(min = 1, max = 15)
    @ConfigItem(keyName = "defaultRadius", name = "Override Radius (Tiles)", description = "The size of the radius. Only used when 'Check For NPC Radius Automatically' is disabled.", position = 5, section = radiusSection)
    default int defaultRadius() {
        return 5;
    }

    @ConfigItem(keyName = "radiusColor", name = "Radius Color", description = "The color of the aggression radius overlay.", position = 6, section = radiusSection)
    default Color radiusColor() {
        return new Color(124, 12, 12);
    }

    @ConfigItem(keyName = "radiusColorByAttackStyle", name = "Color by Attack Style", description = "When enabled, overwrites the radius color with the color of the attack style (melee=yellow, ranged=green, magic=blue).", position = 7, section = radiusSection)
    default boolean radiusColorByAttackStyle() {
        return false;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "radiusOpacity", name = "Radius Opacity", description = "Adjust the opacity of the aggression radius (0 is fully transparent, 100 is fully opaque).", position = 8, section = radiusSection)
    default int radiusOpacity() {
        return 8;
    }

    @ConfigItem(keyName = "dimRadiusInCombat", name = "Dim Radius While in Combat", description = "<html>When enabled, the aggression radius fades to near-invisible<br>while you are actively in combat, then returns to full opacity<br>when combat ends. Reduces visual clutter during fights.</html>", position = 9, section = radiusSection)
    default boolean dimRadiusInCombat() {
        return true;
    }

    @Range(min = 0, max = 100)
    @ConfigItem(keyName = "dimmedRadiusOpacity", name = "Dimmed Radius Opacity %", description = "The opacity the aggression radius fades to while in combat (0 = invisible, 100 = full). Only used when 'Dim Radius While in Combat' is enabled.", position = 10, section = radiusSection)
    default int dimmedRadiusOpacity() {
        return 4;
    }

    @ConfigItem(keyName = "radiusLineOfSight", name = "Line of Sight (LOS) Radius", description = "<html>Dynamically shapes the radius to only show tiles the NPC can actually see,<br>blocking it behind walls/objects.<br><br><b><font color='#ff361fff'>Warning:</font></b> Checking LOS tile-by-tile can impact FPS if many NPCs are on screen.</html>", position = 11, section = radiusSection)
    default boolean radiusLineOfSight() {
        return true;
    }

    @ConfigItem(keyName = "radiusTrueTile", name = "Snap to True Tile", description = "<html>Snaps the aggression radius to the server's strict grid (True Tile) <br>rather than gliding smoothly with the NPC's animation.</html>", position = 12, section = radiusSection)
    default boolean radiusTrueTile() {
        return true;
    }

    @ConfigItem(keyName = "highlightSouthwestTile", name = "Highlight Southwest Tile", description = "Highlights the Southwest tile of the NPC, which is the tile used to calculate its aggression.", position = 13, section = radiusSection)
    default boolean highlightSouthwestTile() {
        return false;
    }

    @ConfigItem(keyName = "southwestTileColor", name = "Southwest Tile Color", description = "The color used to highlight the Southwest tile of the NPC.", position = 14, section = radiusSection)
    default Color southwestTileColor() {
        return new Color(94, 216, 168, 255);
    }

    // ── NPC ID & LEVEL
    // ─────────────────────────────────────────────────────────────

    @ConfigItem(keyName = "showNpcLevel", name = "Show NPC Level", description = "Appends the NPC Combat Level to the left of the tagged NPC name.", position = 0, section = npcIdSection)
    default boolean showNpcLevel() {
        return false;
    }

    @ConfigItem(keyName = "showNpcId", name = "Show Tagged NPC ID", description = "Appends the NPC ID to the left of the tagged NPC name.", position = 1, section = npcIdSection)
    default boolean showNpcId() {
        return false;
    }

    @ConfigItem(keyName = "alwaysShowNpcId", name = "Show Untagged NPC ID", description = "Shows the NPC ID for all untagged NPCs.", position = 2, section = npcIdSection)
    default boolean alwaysShowNpcId() {
        return false;
    }

    @ConfigItem(keyName = "npcDataVersion", name = "NPC Data Version", description = "The date npc_data.json was last rebuilt from the OSRS Wiki for aggression and max-hit data.", position = 3, section = npcIdSection)
    default String npcDataVersion() {
        return "2026-11-01";
    }

    // ── EDGE CASES ─────────────────────────────────────────────────────────────

    @ConfigItem(keyName = "trackTolerance", name = "Track 10-Minute Tolerance", description = "Automatically hides aggression tags after you've been in the same area for 10 minutes. Resets when you run out of the tolerance zone.", position = 1, section = edgeCasesSection)
    default boolean trackTolerance() {
        return true;
    }

    @ConfigItem(keyName = "slayerTaskIntegration", name = "Slayer Task Integration", description = "Dynamically tags task-only aggressors (e.g. Kurasks, Wyverns, Wyrms) when you are on their Slayer task. Makes them passive when off-task.", position = 2, section = edgeCasesSection)
    default boolean slayerTaskIntegration() {
        return true;
    }

    @ConfigItem(keyName = "minigameBehavior", name = "Minigames", description = "<html>Controls the plugin inside raids and combat minigames where standard aggression rules don't apply (or visual clutter is high):<br>&nbsp;&nbsp;<b>Fight Caves</b>, <b>Inferno</b>, <b>Colosseum</b>, <b>NMZ</b><br>&nbsp;&nbsp;<b>The Gauntlet & Corrupted Gauntlet</b><br>&nbsp;&nbsp;<b>Chambers of Xeric</b>, <b>Theatre of Blood</b>, <b>ToA</b><br>&nbsp;&nbsp;<b>Pest Control</b>, <b>Barbarian Assault</b>, <b>Soul Wars</b>, <b>Temple Trekking</b>, <b>GOTR</b><br><br><b>Show Everything</b> \u2014 legacy, all tags visible<br><b>Hide Names, Show Max Hits</b> \u2014 (default) clears the clutter, keeps combat data<br><b>Disable Plugin Completely</b> \u2014 hides everything inside these zones</html>", position = 3, section = edgeCasesSection)
    default MinigameBehavior minigameBehavior() {
        return MinigameBehavior.DISABLE_ENTIRELY;
    }

    @ConfigItem(keyName = "trackGwd", name = "God Wars Dungeon", description = "God items prevent aggression from matching factions.", position = 4, section = edgeCasesSection)
    default boolean trackGwd() {
        return true;
    }

    @ConfigItem(keyName = "trackApeAtoll", name = "Ape Atoll Monkeys", description = "Monkey Greegrees prevent aggression on Ape Atoll.", position = 5, section = edgeCasesSection)
    default boolean trackApeAtoll() {
        return true;
    }

    @ConfigItem(keyName = "trackDesertBandits", name = "Desert Bandits", description = "Saradomin/Zamorak items trigger aggression in the Bandit Camp.", position = 6, section = edgeCasesSection)
    default boolean trackDesertBandits() {
        return true;
    }

    @ConfigItem(keyName = "trackVyrewatch", name = "Darkmeyer Vyres", description = "Vyre noble clothing prevents aggression from Vyres.", position = 7, section = edgeCasesSection)
    default boolean trackVyrewatch() {
        return true;
    }

    @ConfigItem(keyName = "trackRevenants", name = "Wilderness Revenants", description = "A charged Bracelet of Ethereum prevents aggression from Revenants.", position = 8, section = edgeCasesSection)
    default boolean trackRevenants() {
        return true;
    }

    @ConfigItem(keyName = "trackMourners", name = "Mourner Headquarters", description = "Full Mourner gear prevents aggression from Mourners.", position = 9, section = edgeCasesSection)
    default boolean trackMourners() {
        return true;
    }

    @ConfigItem(keyName = "trackBosses", name = "Bosses", description = "Tag boss NPCs with aggression info", position = 10, section = edgeCasesSection)
    default boolean trackBosses() { return false; }

    @ConfigItem(keyName = "trackGoadingPotion", name = "Goading Potion", description = "<html>Displays a 9x9 (4-tile) aggro radius on all attackable NPCs when under the effect of a Goading Potion.<br>Automatically syncs with the game's chat messages.</html>", position = 11, section = edgeCasesSection)
    default boolean trackGoadingPotion() {
        return true;
    }

}
