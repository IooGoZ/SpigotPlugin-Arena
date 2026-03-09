package fr.IooGoZ.Arena;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;


public class eventPlayer implements Listener {
	
	public Main mainfile;
	public eventPlayer(Main main) {
		mainfile = main;
	}
	
	String arenaName;
	Double maxX;
	Double maxY;
	Double maxZ;
	Double minX;
	Double minY;
	Double minZ;
	String world;
	@EventHandler
	public void onMove(PlayerMoveEvent e) {
		Player player = e.getPlayer();
		String arena = player.getCustomName();
		
		if (mainfile.playerList().contains(player)) {
			if (arena.equalsIgnoreCase(arenaName)) {
				Double pX = player.getLocation().getX();
				Double pY = player.getLocation().getY();
				Double pZ = player.getLocation().getZ();
				if (minX-20 > pX || maxX+20 < pX || minZ-20 > pZ || maxZ+20 < pZ || minY-20 > pY || maxY+20 < pY) {
					player.setHealth(0.0f);
					player.removePotionEffect(PotionEffectType.ABSORPTION);
					player.removePotionEffect(PotionEffectType.REGENERATION);
				}
				else if (minX-10 > pX || maxX+10 < pX || minZ-10 > pZ || maxZ+10 < pZ || minY-10 > pY || maxY+10 < pY) {
					mainfile.Zone(player, true);
					player.removePotionEffect(PotionEffectType.ABSORPTION);
					player.removePotionEffect(PotionEffectType.REGENERATION);
				}
				else if (minX > pX || maxX < pX || minZ > pZ || maxZ < pZ || minY > pY || maxY < pY) {
					mainfile.Zone(player, true);
					player.removePotionEffect(PotionEffectType.CONFUSION);
				}
				else if (player.getLocation().getWorld() != Bukkit.getWorld(world)) {
					mainfile.leavePlayer(player);
					mainfile.Zone(player, false);
				}
				else {
					mainfile.Zone(player, false);
				}
			}
			else if (mainfile.getConfig().getConfigurationSection("arena." + arena) != null) {
				arenaName = arena;
				maxX = mainfile.getConfig().getDouble("arena." + arena + ".loc.zone.max.X");
				maxY = mainfile.getConfig().getDouble("arena." + arena + ".loc.zone.max.Y");
				maxZ = mainfile.getConfig().getDouble("arena." + arena  + ".loc.zone.max.Z");
				minX = mainfile.getConfig().getDouble("arena." + arena + ".loc.zone.min.X");
				minY = mainfile.getConfig().getDouble("arena." + arena + ".loc.zone.min.Y");
				minZ = mainfile.getConfig().getDouble("arena." + arena  + ".loc.zone.min.Z");
				world = mainfile.getConfig().getString("arena." + arena  + ".loc.world");
				Double pX = player.getLocation().getX();
				Double pY = player.getLocation().getY();
				Double pZ = player.getLocation().getZ();
				if (player.getLocation().getWorld() != Bukkit.getWorld(world)) {
					mainfile.leavePlayer(player);
					mainfile.Zone(player, false);
				}
				else if (minX-20 > pX || maxX+20 < pX || minZ-20 > pZ || maxZ+20 < pZ || minY-20 > pY || maxY+20 < pY) {
					player.setHealth(0.0f);
					player.removePotionEffect(PotionEffectType.ABSORPTION);
					player.removePotionEffect(PotionEffectType.REGENERATION);
				}
				else if (minX-10 > pX || maxX+10 < pX || minZ-10 > pZ || maxZ+10 < pZ || minY-10 > pY || maxY+10 < pY) {
					mainfile.Zone(player, true);
					player.removePotionEffect(PotionEffectType.ABSORPTION);
					player.removePotionEffect(PotionEffectType.REGENERATION);
				}
				else if (minX > pX || maxX < pX || minZ > pZ || maxZ < pZ || minY > pY || maxY < pY) {
					mainfile.Zone(player, true);
					player.removePotionEffect(PotionEffectType.CONFUSION);
				}
				else {
					mainfile.Zone(player, false);
				}
			}
		}
		
		
	}
	@EventHandler(priority = EventPriority.NORMAL)
	public void onRespawn(PlayerRespawnEvent e) {
		Player player = e.getPlayer();
		if (mainfile.playerList().contains(player)) {
			String arena = player.getCustomName();
			if (mainfile.getConfig().getConfigurationSection("arena." + arena) != null) {
				player.removePotionEffect(PotionEffectType.ABSORPTION);
				player.removePotionEffect(PotionEffectType.REGENERATION);
				Location locLobby = player.getBedSpawnLocation();
				player.teleport(locLobby);
				mainfile.leavePlayer(player);
			}
		}
		
	}
	
	@EventHandler
	public void onDeathPlayer(PlayerDeathEvent e) {
		Player player = e.getEntity().getPlayer();
		if (mainfile.playerList().contains(player)) {
			if (e.getEntity().getKiller() != null) {
				Player killer = e.getEntity().getKiller();
				String victimName = player.getDisplayName();
				String killerName = killer.getDisplayName();
				e.setDeathMessage(ChatColor.YELLOW + victimName + ChatColor.GRAY + " s'est fait tué par " + ChatColor.AQUA + killerName + ChatColor.GRAY + ".");
				killer.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 100, 2), true);
			}
		}
	}
	@EventHandler
	public void onQuit(PlayerQuitEvent e) {
		Player player = (Player) e.getPlayer();
		if (mainfile.playerList().contains(player)) {
			mainfile.leavePlayer(player);
			Double locX = mainfile.getConfig().getDouble("lobby.X");
			Double locY = mainfile.getConfig().getDouble("lobby.Y");
			Double locZ = mainfile.getConfig().getDouble("lobby.Z");
			String locWorld = mainfile.getConfig().getString("lobby.world");
			World world = Bukkit.getWorld(locWorld);
			Location locLobby = new Location(world, locX, locY, locZ);
			player.setBedSpawnLocation(locLobby, true);
		}
	}
}
