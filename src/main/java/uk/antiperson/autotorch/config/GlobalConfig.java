package uk.antiperson.autotorch.config;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.World;
import org.bukkit.block.Block;
import uk.antiperson.autotorch.AutoTorch;

public class GlobalConfig extends Configuration {

    public GlobalConfig(AutoTorch autoTorch) {
        super(autoTorch, "global.yml", true);
    }

    public int getTaskInterval() {
        return getFileConfiguration().getInt("task-interval");
    }

    public boolean isTorchesFromInventory() {
        return getFileConfiguration().getBoolean("torches-from-inventory");
    }

    public boolean isWorldBlacklisted(World world) {
        return getFileConfiguration().getStringList("world-blacklist").contains(world.getName());
    }

    public boolean isBlockTypeBlacklisted(Block block) {
        return getFileConfiguration().getStringList("block-type-blacklist").contains(block.getType().toString());
    }

    public boolean useMenuGui() {
        return getFileConfiguration().getBoolean("use-menu-gui");
    }

    public boolean isWarnNoTorch() {
        return getFileConfiguration().getBoolean("warn-no-torches");
    }

    public Component getWarnNoTorchMessage() {
        String message = getFileConfiguration().getString("warn-no-torches-message", "Tell admins to fix AutoTorch config!");
        Component component = Component.text(message).color(TextColor.color(255, 37, 44)).decoration(TextDecoration.BOLD, false);
        return Component.text("! ").color(TextColor.color(140, 0, 36)).decorate(TextDecoration.BOLD).append(component);
    }
}
