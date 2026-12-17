package com.jarvibe;

import com.jarvibe.config.Config;
import com.jarvibe.feature.CinematicModule;
import com.jarvibe.feature.CloudsOffModule;
import com.jarvibe.feature.CustomMenuModule;
import com.jarvibe.feature.FpsBoostModule;
import com.jarvibe.feature.LowSpecModule;
import com.jarvibe.feature.NoMenuBlurModule;
import com.jarvibe.feature.NoScreenEffectsModule;
import com.jarvibe.feature.LowFireModule;
import com.jarvibe.feature.NoFireOverlayModule;
import com.jarvibe.feature.NoHurtCamModule;
import com.jarvibe.feature.NoPortalModule;
import com.jarvibe.feature.NoNauseaModule;
import com.jarvibe.feature.NoFreezeOverlayModule;
import com.jarvibe.feature.WeatherOffModule;
import com.jarvibe.feature.SkyOffModule;
import com.jarvibe.feature.NoGlintModule;
import com.jarvibe.feature.NoShadowsModule;
import com.jarvibe.feature.NoVignetteModule;
import com.jarvibe.feature.NoFovEffectsModule;
import com.jarvibe.feature.FullbrightModule;
import com.jarvibe.feature.ToggleSprintModule;
import com.jarvibe.feature.AttackIndicatorOffModule;
import com.jarvibe.feature.FastRespawnModule;
import com.jarvibe.feature.ParticlesOffModule;
import com.jarvibe.gui.ClickGuiScreen;
import com.jarvibe.hud.AbsorptionModule;
import com.jarvibe.hud.DateModule;
import com.jarvibe.hud.AirModule;
import com.jarvibe.hud.ArmorModule;
import com.jarvibe.hud.ArrowsModule;
import com.jarvibe.hud.BiomeModule;
import com.jarvibe.hud.BlockBelowModule;
import com.jarvibe.hud.BlockLightModule;
import com.jarvibe.hud.BlockXyzModule;
import com.jarvibe.hud.ChunkModule;
import com.jarvibe.hud.ClockModule;
import com.jarvibe.hud.CompassModule;
import com.jarvibe.hud.CoordsModule;
import com.jarvibe.hud.CpsModule;
import com.jarvibe.hud.AmplifierModule;
import com.jarvibe.hud.ArmorDurabilityModule;
import com.jarvibe.hud.ArmorToughnessModule;
import com.jarvibe.hud.ArmorValueModule;
import com.jarvibe.hud.AttackChargeModule;
import com.jarvibe.hud.AttackDamageModule;
import com.jarvibe.hud.AttackSpeedModule;
import com.jarvibe.hud.BiomeTempModule;
import com.jarvibe.hud.BowChargeModule;
import com.jarvibe.hud.BreakSpeedModule;
import com.jarvibe.hud.CritReadyModule;
import com.jarvibe.hud.DayCountModule;
import com.jarvibe.hud.DifficultyModule;
import com.jarvibe.hud.ElytraModule;
import com.jarvibe.hud.FireTicksModule;
import com.jarvibe.hud.FallDistModule;
import com.jarvibe.hud.FlyingStatusModule;
import com.jarvibe.hud.GappleCountModule;
import com.jarvibe.hud.HeldArmorModule;
import com.jarvibe.hud.HeldFoodModule;
import com.jarvibe.hud.HurtTimeModule;
import com.jarvibe.hud.LagDetectorModule;
import com.jarvibe.hud.LowHealthAlertModule;
import com.jarvibe.hud.KnockbackResistModule;
import com.jarvibe.hud.MountHealthModule;
import com.jarvibe.hud.NearbyHostilesModule;
import com.jarvibe.hud.PearlCountModule;
import com.jarvibe.hud.PotionCountModule;
import com.jarvibe.hud.PotionTimersModule;
import com.jarvibe.hud.ReachModule;
import com.jarvibe.hud.ScoreModule;
import com.jarvibe.hud.ShieldStatusModule;
import com.jarvibe.hud.SneakStatusModule;
import com.jarvibe.hud.SprintStatusModule;
import com.jarvibe.hud.TargetDistanceModule;
import com.jarvibe.hud.TargetHealthModule;
import com.jarvibe.hud.TargetNameModule;
import com.jarvibe.hud.UsingItemModule;
import com.jarvibe.hud.ViewDistanceModule;
import com.jarvibe.hud.CombatTimerModule;
import com.jarvibe.hud.CooldownModule;
import com.jarvibe.hud.ComboModule;
import com.jarvibe.hud.WaterStatusModule;
import com.jarvibe.hud.WeaponReadyModule;
import com.jarvibe.hud.DimensionModule;
import com.jarvibe.hud.DurabilityModule;
import com.jarvibe.hud.EffectsModule;
import com.jarvibe.hud.EntitiesModule;
import com.jarvibe.hud.FpsModule;
import com.jarvibe.hud.GameModeModule;
import com.jarvibe.hud.HeldItemModule;
import com.jarvibe.hud.HealthModule;
import com.jarvibe.hud.HungerModule;
import com.jarvibe.hud.ItemCountModule;
import com.jarvibe.hud.KeystrokesModule;
import com.jarvibe.hud.LookModule;
import com.jarvibe.hud.NetherCoordsModule;
import com.jarvibe.hud.OffhandModule;
import com.jarvibe.hud.PingModule;
import com.jarvibe.hud.PlayersModule;
import com.jarvibe.hud.RamModule;
import com.jarvibe.hud.SaturationModule;
import com.jarvibe.hud.ServerModule;
import com.jarvibe.hud.SessionModule;
import com.jarvibe.hud.SpeedModule;
import com.jarvibe.hud.TeamModule;
import com.jarvibe.hud.TotemsModule;
import com.jarvibe.hud.WatermarkModule;
import com.jarvibe.hud.WeatherModule;
import com.jarvibe.hud.WorldTimeModule;
import com.jarvibe.hud.XpLevelModule;
import com.jarvibe.hud.XpProgressModule;
import com.jarvibe.module.HudModule;
import com.jarvibe.module.Module;
import com.jarvibe.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class JarVibeClient implements ClientModInitializer {
    public static final String MOD_ID = "jarvibe";
    public static final String CLIENT_NAME = "JarVibe";
    public static final String VERSION = "2.5.0";
    public static final int TEXT = 0xFFF3EFE8;
    public static final int MUTED = 0xFF8A857C;
    public static final int PANEL_BG = 0xF014120F;
    public static final int PANEL_LINE = 0xFF2E2A24;
    public static final int ROW_BG = 0xFF1B1815;

    public static final int[] ACCENTS = {0xFFFF9F43, 0xFFFFB84C, 0xFFD7FF64, 0xFF64D7FF, 0xFFFF6480, 0xFFC08CFF, 0xFFF3EFE8};
    public static final String[] ACCENT_NAMES = {"Sunset", "Amber", "Lime", "Cyan", "Red", "Purple", "White"};
    public static int accentIndex = 0;

    public static ModuleManager modules;
    private static boolean arranged = false;
    private static final KeyMapping.Category KEY_CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
    private static KeyMapping openGuiKey;

    public static int getAccent() {
        return ACCENTS[accentIndex];
    }

    public static boolean flagEnabled(String name) {
        Module module = modules != null ? modules.get(name) : null;
        return module != null && module.enabled;
    }

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        modules.add(new WatermarkModule());
        modules.add(new FpsModule());
        modules.add(new CoordsModule());
        modules.add(new PingModule());
        modules.add(new ClockModule());
        modules.add(new CpsModule());
        modules.add(new ArmorModule());
        modules.add(new SpeedModule());
        modules.add(new ServerModule());
        modules.add(new BiomeModule());
        modules.add(new WorldTimeModule());
        modules.add(new DurabilityModule());
        modules.add(new SessionModule());
        modules.add(new KeystrokesModule());
        modules.add(new HealthModule());
        modules.add(new HungerModule());
        modules.add(new SaturationModule());
        modules.add(new AirModule());
        modules.add(new XpLevelModule());
        modules.add(new XpProgressModule());
        modules.add(new HeldItemModule());
        modules.add(new OffhandModule());
        modules.add(new ItemCountModule());
        modules.add(new ArrowsModule());
        modules.add(new TotemsModule());
        modules.add(new CompassModule());
        modules.add(new LookModule());
        modules.add(new BlockLightModule());
        modules.add(new BlockBelowModule());
        modules.add(new BlockXyzModule());
        modules.add(new ChunkModule());
        modules.add(new NetherCoordsModule());
        modules.add(new DimensionModule());
        modules.add(new EntitiesModule());
        modules.add(new PlayersModule());
        modules.add(new GameModeModule());
        modules.add(new TeamModule());
        modules.add(new WeatherModule());
        modules.add(new EffectsModule());
        modules.add(new RamModule());
        modules.add(new DateModule());
        modules.add(new FpsBoostModule());
        modules.add(new LowSpecModule());
        modules.add(new CloudsOffModule());
        modules.add(new ParticlesOffModule());
        modules.add(new CustomMenuModule());
        modules.add(new NoMenuBlurModule());
        modules.add(new NoScreenEffectsModule());
        modules.add(new CinematicModule());
        modules.add(new AttackChargeModule());
        modules.add(new BowChargeModule());
        modules.add(new ShieldStatusModule());
        modules.add(new AttackDamageModule());
        modules.add(new AttackSpeedModule());
        modules.add(new ReachModule());
        modules.add(new ArmorValueModule());
        modules.add(new HurtTimeModule());
        modules.add(new FireTicksModule());
        modules.add(new FallDistModule());
        modules.add(new AbsorptionModule());
        modules.add(new SprintStatusModule());
        modules.add(new SneakStatusModule());
        modules.add(new ElytraModule());
        modules.add(new FlyingStatusModule());
        modules.add(new CombatTimerModule());
        modules.add(new CooldownModule());
        modules.add(new PearlCountModule());
        modules.add(new GappleCountModule());
        modules.add(new PotionCountModule());
        modules.add(new PotionTimersModule());
        modules.add(new NearbyHostilesModule());
        modules.add(new TargetDistanceModule());
        modules.add(new TargetHealthModule());
        modules.add(new TargetNameModule());
        modules.add(new ComboModule());
        modules.add(new ArmorDurabilityModule());
        modules.add(new HeldArmorModule());
        modules.add(new UsingItemModule());
        modules.add(new DayCountModule());
        modules.add(new BiomeTempModule());
        modules.add(new LagDetectorModule());
        modules.add(new BreakSpeedModule());
        modules.add(new AmplifierModule());
        modules.add(new ArmorToughnessModule());
        modules.add(new KnockbackResistModule());
        modules.add(new HeldFoodModule());
        modules.add(new LowHealthAlertModule());
        modules.add(new CritReadyModule());
        modules.add(new MountHealthModule());
        modules.add(new ScoreModule());
        modules.add(new ViewDistanceModule());
        modules.add(new DifficultyModule());
        modules.add(new WaterStatusModule());
        modules.add(new LowFireModule());
        modules.add(new NoFireOverlayModule());
        modules.add(new NoHurtCamModule());
        modules.add(new NoPortalModule());
        modules.add(new NoNauseaModule());
        modules.add(new NoFreezeOverlayModule());
        modules.add(new WeatherOffModule());
        modules.add(new SkyOffModule());
        modules.add(new NoGlintModule());
        modules.add(new NoShadowsModule());
        modules.add(new NoVignetteModule());
        modules.add(new NoFovEffectsModule());
        modules.add(new FullbrightModule());
        modules.add(new ToggleSprintModule());
        modules.add(new AttackIndicatorOffModule());
        modules.add(new FastRespawnModule());
        int hudIndex = 0;
        for (HudModule hud : modules.hudModules()) {
            hud.x = 6 + (hudIndex / 20) * 120;
            hud.y = 6 + (hudIndex % 20) * 16;
            hudIndex++;
        }

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.jarvibe.clickgui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KEY_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!arranged) {
                arranged = true;
                try {
                    com.jarvibe.hud.HudLayoutEditor.autoArrange(modules.hudModules(),
                            client.getWindow().getGuiScaledWidth(),
                            client.getWindow().getGuiScaledHeight());
                } catch (Exception ignored) {
                }
                Config.load(modules);
                Config.save(modules);
            }
            while (openGuiKey.consumeClick()) {
                client.setScreen(new ClickGuiScreen());
            }
            if (client.player == null) {
                return;
            }
            long window = client.getWindow().handle();
            for (Module module : modules.list()) {
                module.onFirstTick(client);
                module.tick(client);
                module.handleKey(window);
            }
        });

        HudRenderCallback.EVENT.register((guiGraphics, deltaTracker) ->
                ClickGuiScreen.drawHud(guiGraphics));
    }
}
