package uk.antiperson.autotorch;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.input.SingleOptionDialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import io.papermc.paper.registry.data.dialog.type.NoticeType;
import io.papermc.paper.registry.event.RegistryEvents;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import uk.antiperson.autotorch.config.ConfigItem;
import uk.antiperson.autotorch.config.Configuration;
import uk.antiperson.autotorch.gui.GuiItem;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ConfigMenu {

    private final Configuration configuration;
    private final Configuration translation;

    public ConfigMenu(Configuration configuration, Configuration translation) {
        this.configuration = configuration;
        this.translation = translation;
    }

    public void create(Player player) {
        List<DialogInput> inputs = new ArrayList<>();
        for (String key : configuration.getFileConfiguration().getKeys(true)) {
            inputs.add(generateItem(key));
        }
        NoticeType type = DialogType.notice(
                ActionButton.builder(Component.text("Finish"))
                        .action(DialogAction.customClick((view, audience) -> {
                            for (DialogInput input : inputs) {
                                String key = input.key().replace('_', '-');
                                Object object = configuration.getFileConfiguration().get(key);
                                ConfigItem configItem = configuration.getFromConfigRegistry(key);
                                Object read;
                                if (object instanceof Integer) {
                                     read = Math.round(view.getFloat(input.key()));
                                } else if (object instanceof Boolean) {
                                    read = view.getBoolean(input.key());
                                } else {
                                    read = view.getText(input.key());
                                }
                                configuration.getFileConfiguration().set(key, read);
                                System.out.println(input.key() + " " + read);
                            }
                            System.out.println("FSDF");
                            try {
                                configuration.save();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }, ClickCallback.Options.builder().uses(1).build())).build());
        Dialog dialog = Dialog.create(builder ->
                builder.empty().base(DialogBase.builder(Component.text("Settings"))
                        .inputs(inputs).build())
                        .type(type));
        player.showDialog(dialog);
    }

    public DialogInput generateItem(String key) {
        Object object = configuration.getFileConfiguration().get(key);
        ConfigItem configItem = configuration.getFromConfigRegistry(key);
        String guiKey = key.replace("-", "_");
        if (object instanceof Boolean) {
            return DialogInput.bool(guiKey, Component.text("Enable " + translation.getFileConfiguration().getString(key))).initial(configuration.getFileConfiguration().getBoolean(key)).build();
        }
        if (object instanceof Integer) {
            int lowerBound = -500;
            int upperBound = 500;
            if (configItem instanceof ConfigItem.IntegerConfigItem) {
                ConfigItem.IntegerConfigItem integerConfigItem = (ConfigItem.IntegerConfigItem) configItem;
                lowerBound = integerConfigItem.getMinBound();
                upperBound = integerConfigItem.getMaxBound();
            }
            if (lowerBound == -500 && upperBound == 500) {
                throw new RuntimeException("Integer config item " + key + " has unset bounds");
            }
            return DialogInput.numberRange(guiKey,
                    Component.text(translation.getFileConfiguration().getString(key)),
                    lowerBound,
                    upperBound).step(1.0f).initial((float) configuration.getFileConfiguration().getInt(key)).build();
        }
        if (configItem instanceof ConfigItem.EnumConfigItem) {
            List<SingleOptionDialogInput.OptionEntry> options = new ArrayList<>();
            ConfigItem.EnumConfigItem enumConfigItem = (ConfigItem.EnumConfigItem) configItem;
            for (Enum<?> enumConstant : enumConfigItem.getValue().getEnumConstants()) {
                boolean isSelected = enumConstant.toString().equals(object.toString());
                options.add(SingleOptionDialogInput.OptionEntry.create(enumConstant.toString(), Component.text(enumConstant.toString()), isSelected));
            }
            return DialogInput.singleOption(guiKey,
                    Component.text(translation.getFileConfiguration().getString(key)),
                    options).build();
        }
        throw new RuntimeException("I don't know how to handle type " + object.getClass());
    }
}
