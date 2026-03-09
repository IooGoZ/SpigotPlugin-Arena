package fr.IooGoZ.Arena;

import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;

public class Events {

	public static void registerEvents(Main main) {
		PluginManager PlManag = Bukkit.getPluginManager();
		PlManag.registerEvents(new eventPlayer(main), main);
		
	}

}
