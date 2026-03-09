package fr.IooGoZ.Arena;

import java.util.ArrayList;
import java.util.List;


import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import fr.IooGoZ.Arena.commands.Command;


public class Main extends JavaPlugin {
	
	@Override
	public void onEnable() {
		Server server = getServer() ;
		ConsoleCommandSender console = server.getConsoleSender();
		console.sendMessage(ChatColor.AQUA + "[ARENA] - Demarrage d'Arena");
		this.saveDefaultConfig();
		Events.registerEvents(this);
		getCommand("arena").setExecutor(new Command(this));
	}
	@Override
	public void onDisable() {
		for(Player player: Bukkit.getOnlinePlayers()){
			if(playerList().contains(player)) {
				player.sendMessage(ChatColor.GOLD + "Vous avez été renvoyé au lobby pour cause d'interruption du plugin.");
				leavePlayer(player);
			}
		}
		Server server = getServer() ;
		ConsoleCommandSender console = server.getConsoleSender();
		console.sendMessage(ChatColor.AQUA + "[ARENA] - Demarrage d'Arena");
	}
	
	private static List<Player> playerList = new ArrayList<>();
	public List<Player> playerList() {
		return playerList;
		
	}
	public boolean leavePlayer(Player player) {
		player.getInventory().clear();
		player.getInventory().setArmorContents(null);
		player.setLevel(0);
		player.setCustomName(player.getName());
		for (PotionEffect effect : player.getActivePotionEffects()) {
			player.removePotionEffect(effect.getType());
		}
		Double locX = getConfig().getDouble("lobby.X");
		Double locY = getConfig().getDouble("lobby.Y");
		Double locZ = getConfig().getDouble("lobby.Z");
		Float locPitch = Float.parseFloat(getConfig().getString("lobby.pitch"));
		Float locYaw = Float.parseFloat(getConfig().getString("lobby.yaw"));
		String locWorld = getConfig().getString("lobby.world");
		World world = Bukkit.getWorld(locWorld);
		Location locLobby = new Location(world, locX, locY, locZ, locPitch, locYaw);
		player.teleport(locLobby);
		playerList().remove(player);
		Zone(player, false);
		return true;
	}
	public boolean joinPlayer(Player player, String arena) {
		
		return true;
	}
	public boolean Zone(Player player, boolean activeEffect) {
		if (activeEffect == false) {
			player.removePotionEffect(PotionEffectType.BLINDNESS);
			player.removePotionEffect(PotionEffectType.WITHER);
			player.removePotionEffect(PotionEffectType.CONFUSION);
		}
		else if (activeEffect == true) {
			player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 100000, 1, false, false));
			player.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 100000, 8, false, false));
			player.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 100000, 1, false, false));
		}
		
		return true;	
	}
}
