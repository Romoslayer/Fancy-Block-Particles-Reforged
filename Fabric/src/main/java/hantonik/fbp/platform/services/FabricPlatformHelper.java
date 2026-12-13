package hantonik.fbp.platform.services;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public final class FabricPlatformHelper implements IPlatformHelper {
    @Override
    public String getModVersion(String modId) {
        var version = FabricLoader.getInstance().getModContainer(modId).orElseThrow().getMetadata().getVersion().getFriendlyString();

        // Versions are "<mc>-<mod>" (e.g. 26.4-1.0.6); return the part after the first dash, as NeoForge/Forge's getQualifier() does
        var dash = version.indexOf('-');

        return dash < 0 ? version : version.substring(dash + 1);
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }
}
