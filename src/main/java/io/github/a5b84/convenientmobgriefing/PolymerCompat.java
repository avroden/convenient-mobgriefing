package io.github.a5b84.convenientmobgriefing;

import eu.pb4.polymer.core.api.other.PolymerGameRule;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.level.gamerules.GameRule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hides the mod's game rules from clients on dedicated servers, using Polymer when it is installed.
 *
 * <p>Fabric API 0.169.5 started syncing the game rule registry, and it refuses every client that
 * doesn't have all the synced entries. Without this, players would need the mod to join. See <a
 * href="https://github.com/FabricMC/fabric-api/issues/5746">fabric-api#5746</a>.
 */
final class PolymerCompat {

  private static final Logger LOGGER = LoggerFactory.getLogger("convenient-mobgriefing");

  private static final boolean IS_DEDICATED_SERVER =
      FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
  private static final boolean IS_POLYMER_LOADED =
      FabricLoader.getInstance().isModLoaded("polymer-core");

  private PolymerCompat() {}

  static <T> GameRule<T> hideFromClients(GameRule<T> rule) {
    if (IS_DEDICATED_SERVER && IS_POLYMER_LOADED) {
      PolymerGameRule.registerOverlay(rule);
    }
    return rule;
  }

  static void warnIfRulesAreSynced() {
    if (IS_DEDICATED_SERVER && !IS_POLYMER_LOADED) {
      LOGGER.warn(
          "Polymer is not installed, so players without Convenient mobGriefing cannot join this"
              + " server. Install Polymer on the server to let them in.");
    }
  }
}
