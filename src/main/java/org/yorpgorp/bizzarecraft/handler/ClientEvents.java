package org.yorpgorp.bizzarecraft.handler;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import org.yorpgorp.bizzarecraft.Bizzarecraft;
import org.yorpgorp.bizzarecraft.gamerules.BizzareGameRules;
import org.yorpgorp.bizzarecraft.keybinds.Keybinds;
import org.yorpgorp.bizzarecraft.shadereffects.BlackFlashTicking;
import org.yorpgorp.bizzarecraft.sounds.BizzareSounds;


@EventBusSubscriber(modid = Bizzarecraft.MODID)
public class ClientEvents {
    private static boolean blackShaderToggled = false;

    private static final Component HelloWorld = Component.translatable("Hello world!");

    //runs every tick
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        BlackFlashTicking.tick();

        if (Keybinds.INSTANCE.menuKey.consumeClick() && minecraft.player != null) {
            //minecraft.player.sendSystemMessage(HelloWorld);
            toggleBlackflash();
        }
    }

    public static void enableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.loadEffect(
                    // path inside assets/<modid>/...
                    ResourceLocation.fromNamespaceAndPath(
                            "bizzarecraft",
                            "shaders/post/blackflash.json"
                    )
            );
        });
//        RenderSystem.recordRenderCall(() -> {
//            Minecraft.getInstance().gameRenderer.loadEffect(
//                    // vanilla invert shader json
//                    ResourceLocation.fromNamespaceAndPath(
//                            "minecraft",
//                            "shaders/post/blackflash.json"
//                    )
//            );
//        });
    }
    public static void disableBlackflash() {
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.recordRenderCall(() -> {
            mc.gameRenderer.shutdownEffect();
        });
    }

    private static boolean shaderEnabled = false;
    //turns the filter on and off
    public static void toggleBlackflash() {
        if (shaderEnabled) {
            disableBlackflash();
        } else {
            enableBlackflash();
        }
        shaderEnabled = !shaderEnabled;
    }
    //activates on hit from entity
    @SubscribeEvent
    public static void onLivingIncomingDamage(LivingDamageEvent.Pre event) {
        // Only run on server side
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if(victim.isInvulnerable()) return;

        DamageSource source = event.getSource();

        // Attacking entity (projectiles, etc. map back to owner)
        var attacker = source.getEntity();  // nullable

        //if they dont take damage refuse
        if (victim.isInvulnerableTo(source)) return;

        if (attacker instanceof ServerPlayer player) {

            if(!event.getSource().is(DamageTypes.PLAYER_ATTACK)) return;

            ServerLevel level = player.serverLevel();
            int value = player.getPersistentData().getInt("black_flash_number");
            double mastery = player.getPersistentData().getDouble("black_flash_mastery");
            double valuef = value * mastery;
            double chance = level.getGameRules().getRule(BizzareGameRules.BLACKFLASHCHANCE).get();
            float rawDamage = event.getOriginalDamage();
            RandomSource random = player.level().random;
            chance = chance/(100.0);
            chance = chance * valuef;

            if(random.nextFloat() < chance){
                BlackFlashTicking.start();

                level.playSound(
                        /* player */ null,       // null = send to all players
                        /* x */ victim.getX(),
                        /* y */ victim.getY(),
                        /* z */ victim.getZ(),
                        /* sound */ BizzareSounds.BLACK_FLASH.get(),
                        /* category */ SoundSource.PLAYERS,
                        /* volume */ 1.0F,
                        /* pitch  */ 1.0F
                );
                //on fourth hit do quintuple damage
                if(value >= 4){
                    player.getPersistentData().putInt("black_flash_number", 1);
                    event.setNewDamage((rawDamage*4));
                    player.sendSystemMessage(
                            Component.literal("BLACK FLASH! :: " + (value) + "|| DAMAGE :: " + event.getNewDamage())
                    );
                    player.getPersistentData().putDouble("black_flash_mastery", mastery + 0.1);
                    return;
                }
                //do double damage for a crit
                value++;
                player.getPersistentData().putInt("black_flash_number", value);
                event.setNewDamage((rawDamage*2));
                player.sendSystemMessage(
                        Component.literal("BLACK FLASH! :: " + (value-1) + "|| DAMAGE :: " + event.getNewDamage())
                );
            }
        }
    }
}