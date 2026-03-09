package fr.IooGoZ.Arena.commands;




import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import fr.IooGoZ.Arena.Kit;
import fr.IooGoZ.Arena.Main;

public class Command implements CommandExecutor {
	
	private Double maxX;
	private Double minX;
	
	private Double maxY;
	private Double minY;
	
	private Double maxZ;
	private Double minZ;
	
	public Object config[] = new Object[11];
	public Main mainfile;
	public Command(Main main) {
		mainfile = main;
	}
	@Override
	public boolean onCommand(CommandSender sender, org.bukkit.command.Command cmd, String msg, String[] args) {
		
			if (cmd.getName().equalsIgnoreCase("arena")) {
				if (sender instanceof Player) {
					Player player = (Player) sender;
				
				if (args.length>=1) {
					if (player.hasPermission("arena.create")) {
						if (args[0].equalsIgnoreCase("create")) {
							if (args.length>=2) {
								config[0] = args[1].toLowerCase();
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "Le nom a été définit.");
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena create <name>");
							}
						}
						else if (args[0].equalsIgnoreCase("pos1")) {
							if (args.length>=2) {
								if (args[1].equalsIgnoreCase(config[0].toString())) {
									config[1] = "" + player.getLocation().getX();
									config[2] = "" + player.getLocation().getY();
									config[3] = "" + player.getLocation().getZ();
									player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "La position 1 a été définit.");
								}
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena pos1 <name>");
							}
						}
						else if (args[0].equalsIgnoreCase("pos2")) {
							if (args.length>=2) {
								if (args[1].equalsIgnoreCase(config[0].toString())) {
									config[4] = "" + player.getLocation().getX();
									config[5] = "" + player.getLocation().getY();
									config[6] = "" + player.getLocation().getZ();
									config[7] = "" + player.getLocation().getWorld().getName();
									player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "La position 2 a été définit.");
								}
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena pos1 <name>");
							}
						}
						else if (args[0].equalsIgnoreCase("setspawn")) {
							if (args.length>=2) {
								if (args[1].equalsIgnoreCase(config[0].toString())) {
									config[8] = "" + player.getLocation().getX();
									config[9] = "" + player.getLocation().getY();
									config[10] = "" + player.getLocation().getZ();
									player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "La position du spawn a été définit.");
								}
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena pos1 <name>");
							}
						}
						else if (args[0].equalsIgnoreCase("save")) {
							if (args.length>=2) {
								if (args[1].equalsIgnoreCase(config[0].toString())) {
									
									if (Double.parseDouble(config[1].toString()) > Double.parseDouble(config[4].toString())) {
										maxX = Double.parseDouble(config[1].toString());
										minX = Double.parseDouble(config[4].toString());
									}
									else {
										maxX = Double.parseDouble(config[4].toString());
										minX = Double.parseDouble(config[1].toString());
									}
									if (Double.parseDouble(config[2].toString()) > Double.parseDouble(config[5].toString())) {
										maxY = Double.parseDouble(config[2].toString());
										minY = Double.parseDouble(config[5].toString());
									}
									else {
										maxY = Double.parseDouble(config[5].toString());
										minY = Double.parseDouble(config[2].toString());
									}
									if (Double.parseDouble(config[3].toString()) > Double.parseDouble(config[6].toString())) {
										maxZ = Double.parseDouble(config[3].toString());
										minZ = Double.parseDouble(config[6].toString());
									}
									else {
										maxZ = Double.parseDouble(config[6].toString());
										minZ = Double.parseDouble(config[3].toString());
									}
									mainfile.getConfig().set("arena." + config[0] + ".name", config[0]);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.max.X", maxX);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.max.Y", maxY);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.max.Z", maxZ);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.min.X", minX);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.min.Y", minY);
									mainfile.getConfig().set("arena." + config[0] + ".loc.zone.min.Z", minZ);
									mainfile.getConfig().set("arena." + config[0] + ".loc.world", config[7].toString());
									mainfile.getConfig().set("arena." + config[0] + ".loc.spawn.X", Double.parseDouble((String) config[8]));
									mainfile.getConfig().set("arena." + config[0] + ".loc.spawn.Y", Double.parseDouble((String) config[9]));
									mainfile.getConfig().set("arena." + config[0] + ".loc.spawn.Z", Double.parseDouble((String) config[10]));
									
									mainfile.saveConfig();
									player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "L'arène a été sauvegardée.");
								}
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena save <name>");
							}
						}
						else if (args[0].equalsIgnoreCase("setlobby")) {
							Location locPlayer = player.getLocation();
							mainfile.getConfig().set("lobby.X", locPlayer.getX());
							mainfile.getConfig().set("lobby.Y", locPlayer.getY());
							mainfile.getConfig().set("lobby.Z", locPlayer.getZ());
							mainfile.getConfig().set("lobby.pitch", locPlayer.getPitch());
							mainfile.getConfig().set("lobby.yaw", locPlayer.getYaw());
							mainfile.getConfig().set("lobby.world", locPlayer.getWorld().getName());
							mainfile.saveConfig();
							player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "La position du Lobby a été définit.");
						}
					}
					else {
						player.sendMessage("§eNavré, il vous faudra la permission pour faire ça.");
					}
					if (player.hasPermission("arena.join")) {
						if (args[0].equalsIgnoreCase("join")) {
							if (mainfile.getConfig().getConfigurationSection("arena." + args[1]) != null) {
								String arena = args[1].toLowerCase().toString();
								Double locX = mainfile.getConfig().getDouble("arena." + arena + ".loc.spawn.X");
								Double locY = mainfile.getConfig().getDouble("arena." + arena + ".loc.spawn.Y");
								Double locZ = mainfile.getConfig().getDouble("arena." + arena  + ".loc.spawn.Z");
								String locWorld = mainfile.getConfig().getString("arena." + arena + ".loc.world");
								World world = Bukkit.getWorld(locWorld);
								Location locSpawn = new Location(world, locX, locY, locZ);
								player.teleport(locSpawn);
								player.setCustomName(arena);
								player.setBedSpawnLocation(locSpawn, true);
								if (!mainfile.playerList().contains(player)) mainfile.playerList().add(player);
								//player.sendMessage(arena + " " + locX + "; " + locY + "; " + locZ + "; " + locWorld + " " + player.getCustomName());
								player.setHealth(20.0f);
								player.setFoodLevel(20);
								player.getInventory().clear();
								player.setGameMode(GameMode.SURVIVAL);
								player.setBedSpawnLocation(locSpawn);
								Kit.giveKit(player);
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "L'arène ciblé n'éxiste pas.");
							}
						}
						if (args[0].equalsIgnoreCase("leave")) {
							if (mainfile.playerList().contains(player)) {
								mainfile.leavePlayer(player);
							}
							else {
								player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "Vous n'êtes pas en partie.");
							}
						}
					}
					
					else {
						player.sendMessage("§eNavré, il vous faudra la permission pour faire ça.");
					}
				}
				else {
					player.sendMessage(ChatColor.AQUA + "[Arena] - " + ChatColor.ITALIC + "/arena [create,pos1,pos2,save,join]");
				}
			}
			else {
				sender.sendMessage(ChatColor.YELLOW + "Vous devez être un joueur en jeu.");
			}
		}
		return false;
	}

}
