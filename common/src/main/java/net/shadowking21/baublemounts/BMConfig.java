package net.shadowking21.baublemounts;

import ca.spottedleaf.yamlconfig.annotation.Adaptable;
import ca.spottedleaf.yamlconfig.annotation.Serializable;
import ca.spottedleaf.yamlconfig.config.YamlConfig;
import dev.architectury.platform.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Adaptable(useDeclarationOrder = true)
public class BMConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(Baublemounts.MOD_ID);

    @Serializable(comment = "This is cooldown value of mount spawn in SECONDS. Default: 5")
    public int cooldownValue = 5;

    @Serializable(comment = "If true, Mount Bauble will be destroyed when the mount is released,\notherwise the Mount Bauble will remain in your hand without the mount inside it. Default: true")
    public boolean destructionUponRelease = true;

    @Serializable(comment = "If true, Broken Mount Bauble will appear in the slot when the mount dies,\notherwise, it will not appear and the mount cannot be resurrected. Default: true")
    public boolean brokenBaubleAppearance = true;

    @Serializable(comment = "If true, custom tooltip is shows on Bauble Mounts items. Default: true")
    public boolean isCustomTooltipRender = true;

    @Serializable(comment = "A blacklist of entities (It is assumed that mounts) that cannot be placed in Mount Bauble or Vehicle Key.\nExample: minecraft:horse")
    public List<String> mountList = new ArrayList<>(List.of("modname:entityname"));

    private static final long CHECK_INTERVAL = 1_000_000_000L;

    public static volatile BMConfig config = new BMConfig();

    private static long nextCheck;
    private static long loadedModified;
    private static long loadedLength;

    public static synchronized void load() {
        File file = file();
        try {
            YamlConfig<BMConfig> yaml = new YamlConfig<>(BMConfig.class, new BMConfig());
            if (file.isFile()) {
                yaml.load(file);
            }
            config = yaml.config;
            yaml.save(file);
        } catch (Exception exception) {
            LOGGER.error("Failed to load config {}", file, exception);
        }
        loadedModified = file.lastModified();
        loadedLength = file.length();
    }

    public static synchronized void reloadIfChanged() {
        long now = System.nanoTime();
        if (now - nextCheck < 0) {
            return;
        }
        nextCheck = now + CHECK_INTERVAL;

        File file = file();
        if (file.length() > 0 && (file.lastModified() != loadedModified || file.length() != loadedLength)) {
            load();
            LOGGER.info("Reloaded config {}", file);
        }
    }

    public boolean isBlacklisted(String entityId) {
        return mountList != null && mountList.contains(entityId);
    }

    private static File file() {
        return Platform.getConfigFolder().resolve(Baublemounts.MOD_ID + ".yml").toFile();
    }
}
