package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

public class HeldFoodModule extends HudModule {
    public HeldFoodModule() { super("Held Food", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemStack stack = mc.player.getItemInHand(InteractionHand.MAIN_HAND);
        FoodProperties food = stack.get(DataComponents.FOOD);
        if (food == null) {
            FoodProperties off = mc.player.getOffhandItem().get(DataComponents.FOOD);
            food = off;
        }
        if (food == null) {
            panel(g, mc, "Food: none held", JarVibeClient.MUTED);
        } else {
            panel(g, mc, "Food +" + food.nutrition(), 0xFFFFD764);
        }
    }
}
