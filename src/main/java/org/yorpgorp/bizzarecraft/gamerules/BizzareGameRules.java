package org.yorpgorp.bizzarecraft.gamerules;

import net.minecraft.world.level.GameRules;

public class BizzareGameRules {
    //creates config for gamerules
    public static final GameRules.Key<GameRules.IntegerValue> BLACKFLASHCHANCE =
            GameRules.register(
                    "blackFlashChance",                    // command name: /gamerule myIntRule <value>
                    GameRules.Category.PLAYER,      // which category it shows under in UI
                    GameRules.IntegerValue.create(10) // default value
            );
}