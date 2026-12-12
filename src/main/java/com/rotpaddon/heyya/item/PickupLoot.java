package com.rotpaddon.heyya.item;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.rotpaddon.heyya.AddonMain;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.item.EnchantedBookItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

/** Loot table for the "Watch Behind" ability pickup. */
public class PickupLoot {

    /**
     * Chances (100% total): knife 60%, one-use iron axe 20%,
     * Molotov + Flint and Steel together 15%, Aja Stone 4%, Totem 1%.
     */
    public static List<ItemStack> roll(Random random) {
        int roll = random.nextInt(100);
        List<ItemStack> rewards = new ArrayList<>();
        if (roll < 60) {
            rewards.add(fromRegistry("knife"));
        } else if (roll < 80) {
            rewards.add(singleUseIronAxe());
        } else if (roll < 95) {
            // The 15% reward is a pair: both items are granted together.
            rewards.add(fromRegistry("molotov"));
            rewards.add(new ItemStack(Items.FLINT_AND_STEEL));
        } else if (roll < 99) {
            rewards.add(fromRegistry("aja_stone"));
        } else {
            rewards.add(new ItemStack(Items.TOTEM_OF_UNDYING));
        }
        return rewards;
    }

    /** Automatic resource pickup table is unchanged. */
    public static ItemStack rollResource(Random random) {
        int roll = random.nextInt(100);
        if (roll < 30) {
            return new ItemStack(Items.IRON_INGOT);
        }
        if (roll < 60) {
            return new ItemStack(Items.GOLD_INGOT);
        }
        if (roll < 80) {
            return new ItemStack(Items.DIAMOND);
        }
        if (roll < 95) {
            return new ItemStack(Items.EMERALD);
        }
        return randomEnchantedBook(random);
    }

    private static ItemStack randomEnchantedBook(Random random) {
        List<Enchantment> enchantments = new ArrayList<>();
        for (Enchantment enchantment : ForgeRegistries.ENCHANTMENTS.getValues()) {
            if (!enchantment.isCurse()) {
                enchantments.add(enchantment);
            }
        }
        if (enchantments.isEmpty()) {
            return new ItemStack(Items.DIAMOND);
        }
        Enchantment chosen = enchantments.get(random.nextInt(enchantments.size()));
        int level = 1 + random.nextInt(Math.max(1, chosen.getMaxLevel()));
        return EnchantedBookItem.createForEnchantment(new EnchantmentData(chosen, level));
    }

    /** Resolves an item from the JoJo mod registry. */
    private static ItemStack fromRegistry(String name) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation("jojo", name));
        if (item == null || item == Items.AIR) {
            AddonMain.LOGGER.warn("Hey Ya!: item jojo:{} was not found; using a stick as fallback", name);
            return new ItemStack(Items.STICK);
        }
        return new ItemStack(item);
    }

    private static ItemStack singleUseIronAxe() {
        ItemStack axe = new ItemStack(Items.IRON_AXE);
        axe.setDamageValue(axe.getMaxDamage() - 1);
        return axe;
    }
}
