package org.drantiss;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class NoAdventureInteract extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("NoAdventureInteract 已启用！");
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (player.getGameMode() != GameMode.ADVENTURE) {
            return;
        }
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        Block block = event.getClickedBlock();
        if (block == null) return;
        Material type = block.getType();
        if (isInteractableBlock(type)) {
            event.setCancelled(true);
            player.sendMessage("§c请输出/qq指令并按照提示绑定qq邮箱~");
        }
    }

    private boolean isInteractableBlock(Material material) {
        // 容器类
        if (material == Material.CHEST ||
                material == Material.TRAPPED_CHEST ||
                material == Material.ENDER_CHEST ||
                material == Material.BARREL ||
                material == Material.SHULKER_BOX ||
                material == Material.WHITE_SHULKER_BOX ||
                material == Material.ORANGE_SHULKER_BOX ||
                material == Material.MAGENTA_SHULKER_BOX ||
                material == Material.LIGHT_BLUE_SHULKER_BOX ||
                material == Material.YELLOW_SHULKER_BOX ||
                material == Material.LIME_SHULKER_BOX ||
                material == Material.PINK_SHULKER_BOX ||
                material == Material.GRAY_SHULKER_BOX ||
                material == Material.LIGHT_GRAY_SHULKER_BOX ||
                material == Material.CYAN_SHULKER_BOX ||
                material == Material.PURPLE_SHULKER_BOX ||
                material == Material.BLUE_SHULKER_BOX ||
                material == Material.BROWN_SHULKER_BOX ||
                material == Material.GREEN_SHULKER_BOX ||
                material == Material.RED_SHULKER_BOX ||
                material == Material.BLACK_SHULKER_BOX ||
                material == Material.FURNACE ||
                material == Material.BLAST_FURNACE ||
                material == Material.SMOKER ||
                material == Material.DISPENSER ||
                material == Material.DROPPER ||
                material == Material.HOPPER ||
                material == Material.BREWING_STAND ||
                material == Material.ENCHANTING_TABLE ||
                material == Material.ANVIL ||
                material == Material.CHIPPED_ANVIL ||
                material == Material.DAMAGED_ANVIL ||
                material == Material.BEACON ||
                material == Material.JUKEBOX ||
                material == Material.COMPOSTER ||
                material == Material.STONECUTTER ||
                material == Material.GRINDSTONE ||
                material == Material.CARTOGRAPHY_TABLE ||
                material == Material.LOOM ||
                material == Material.CAULDRON ||
                material == Material.WATER_CAULDRON ||
                material == Material.LAVA_CAULDRON ||
                material == Material.POWDER_SNOW_CAULDRON ||
                material == Material.NOTE_BLOCK ||
                material == Material.RESPAWN_ANCHOR ||
                material == Material.DAYLIGHT_DETECTOR ||
                material == Material.OBSERVER ||
                material == Material.REPEATER ||
                material == Material.COMPARATOR ||
                material == Material.LEVER ||
                material == Material.OAK_BUTTON ||
                material == Material.SPRUCE_BUTTON ||
                material == Material.BIRCH_BUTTON ||
                material == Material.JUNGLE_BUTTON ||
                material == Material.ACACIA_BUTTON ||
                material == Material.DARK_OAK_BUTTON ||
                material == Material.CRIMSON_BUTTON ||
                material == Material.WARPED_BUTTON ||
                material == Material.STONE_BUTTON ||
                material == Material.OAK_DOOR ||
                material == Material.SPRUCE_DOOR ||
                material == Material.BIRCH_DOOR ||
                material == Material.JUNGLE_DOOR ||
                material == Material.ACACIA_DOOR ||
                material == Material.DARK_OAK_DOOR ||
                material == Material.CRIMSON_DOOR ||
                material == Material.WARPED_DOOR ||
                material == Material.IRON_DOOR ||
                material == Material.OAK_TRAPDOOR ||
                material == Material.SPRUCE_TRAPDOOR ||
                material == Material.BIRCH_TRAPDOOR ||
                material == Material.JUNGLE_TRAPDOOR ||
                material == Material.ACACIA_TRAPDOOR ||
                material == Material.DARK_OAK_TRAPDOOR ||
                material == Material.CRIMSON_TRAPDOOR ||
                material == Material.WARPED_TRAPDOOR ||
                material == Material.IRON_TRAPDOOR ||
                material == Material.SPRUCE_FENCE_GATE ||
                material == Material.BIRCH_FENCE_GATE ||
                material == Material.JUNGLE_FENCE_GATE ||
                material == Material.ACACIA_FENCE_GATE ||
                material == Material.DARK_OAK_FENCE_GATE ||
                material == Material.CRIMSON_FENCE_GATE ||
                material == Material.WARPED_FENCE_GATE ||
                material == Material.REDSTONE_WIRE ||
                material == Material.WHITE_BED ||
                material == Material.ORANGE_BED ||
                material == Material.MAGENTA_BED ||
                material == Material.LIGHT_BLUE_BED ||
                material == Material.YELLOW_BED ||
                material == Material.LIME_BED ||
                material == Material.PINK_BED ||
                material == Material.GRAY_BED ||
                material == Material.LIGHT_GRAY_BED ||
                material == Material.CYAN_BED ||
                material == Material.PURPLE_BED ||
                material == Material.BLUE_BED ||
                material == Material.BROWN_BED ||
                material == Material.GREEN_BED ||
                material == Material.RED_BED ||
                material == Material.BLACK_BED) {
            return true;
        }

        return false;
    }
}