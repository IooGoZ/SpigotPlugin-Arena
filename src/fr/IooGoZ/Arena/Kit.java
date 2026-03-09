package fr.IooGoZ.Arena;

import java.util.Arrays;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class Kit {
	public static void giveKit (Player player) {
		
		player.setLevel(5);
		ItemStack sword = new ItemStack(Material.IRON_SWORD, 1);
		ItemMeta swordMeta = sword.getItemMeta();
		swordMeta.setDisplayName("§5Epée de la mort qui tue pas");
		swordMeta.setLore(Arrays.asList("§eEpée de " + player.getName()));
		sword.setItemMeta(swordMeta);
		sword.addEnchantment(Enchantment.DAMAGE_ALL, 3);
		sword.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().addItem(sword);
		
		ItemStack bow = new ItemStack(Material.BOW, 1);
		ItemMeta bowMeta = bow.getItemMeta();
		bowMeta.setDisplayName("§5The Bow");
		bowMeta.setLore(Arrays.asList("§eArc de " + player.getName()));
		bow.setItemMeta(bowMeta);
		bow.addEnchantment(Enchantment.ARROW_DAMAGE, 3);
		bow.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().addItem(bow);
		
		ItemStack helmet = new ItemStack(Material.DIAMOND_HELMET, 1);
		ItemMeta helmetMeta = helmet.getItemMeta();
		helmetMeta.setDisplayName("§5The Helmet");
		helmetMeta.setLore(Arrays.asList("§eCasque de " + player.getName()));
		helmet.setItemMeta(helmetMeta);
		helmet.addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		helmet.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().setHelmet(helmet);
		
		ItemStack chestplate = new ItemStack(Material.DIAMOND_CHESTPLATE, 1);
		ItemMeta chestplateMeta = chestplate.getItemMeta();
		chestplateMeta.setDisplayName("§5The Chestplate");
		chestplateMeta.setLore(Arrays.asList("§ePlastron de " + player.getName()));
		chestplate.setItemMeta(chestplateMeta);
		chestplate.addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		chestplate.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().setChestplate(chestplate);
		
		ItemStack leggings = new ItemStack(Material.IRON_LEGGINGS, 1);
		ItemMeta leggingsMeta = leggings.getItemMeta();
		leggingsMeta.setDisplayName("§5The Leggings");
		leggingsMeta.setLore(Arrays.asList("§eJambières de " + player.getName()));
		leggings.setItemMeta(leggingsMeta);
		leggings.addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 3);
		leggings.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().setLeggings(leggings);
		
		ItemStack boots = new ItemStack(Material.IRON_BOOTS, 1);
		ItemMeta bootsMeta = boots.getItemMeta();
		bootsMeta.setDisplayName("§5The Boots");
		bootsMeta.setLore(Arrays.asList("§eBottes de " + player.getName()));
		boots.setItemMeta(bootsMeta);
		boots.addEnchantment(Enchantment.PROTECTION_ENVIRONMENTAL, 2);
		boots.addEnchantment(Enchantment.PROTECTION_FALL, 2);
		boots.addEnchantment(Enchantment.DURABILITY, 3);
		player.getInventory().setBoots(boots);
		
		ItemStack goldenApple = new ItemStack(Material.GOLDEN_APPLE, 2);
		player.getInventory().addItem(goldenApple);
		
		ItemStack cookedBeef = new ItemStack(Material.COOKED_BEEF, 32);
		player.getInventory().addItem(cookedBeef);
		
		ItemStack arrow = new ItemStack(Material.ARROW, 16);
		player.getInventory().setItem(9, arrow);
	}
}
