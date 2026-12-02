package com.valleydevteam.valleycraft;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;

@EventBusSubscriber(modid = ValleyCraft.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    static void spawnMobEvent(FinalizeSpawnEvent event) {
        var mob = event.getEntity();
        if (mob instanceof AbstractSkeleton) {
            mob.setItemSlot(EquipmentSlot.HEAD, Items.IRON_HELMET.getDefaultInstance());
            var server = mob.level().getServer();
            server.schedule(server.wrapRunnable(() -> {
                if (mob.isRemoved()) return;
                mob.setItemSlot(EquipmentSlot.MAINHAND, Items.IRON_SWORD.getDefaultInstance());
                mob.setItemSlot(EquipmentSlot.OFFHAND, Items.SHIELD.getDefaultInstance());
            }));
        }
    }

    @SubscribeEvent
    static void addTooltips(AddAttributeTooltipsEvent event) {
        ItemStack stack = event.getStack();
        if (stack.is(Items.APPLE)) {
            event.addTooltipLines(Component.literal("It's made of wood o-o"));
        }
    }
}
