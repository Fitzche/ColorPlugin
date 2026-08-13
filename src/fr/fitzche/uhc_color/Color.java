package fr.fitzche.uhc_color;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import PlayerColorboard.Colorboard;
import fr.fitzche.uhc_color.Gui.PlayerGui;
import fr.fitzche.uhc_color.Gui.chooseColorGui;

public class Color implements CommandExecutor {

	@Deprecated
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String msg, String[] args) {
		// If the sender is not a player, we return instantly.
		if (!(sender instanceof Player)) {
			System.out.println("The sender should be a player.");
			return false;
		}

		// Then, we can cast the Player from the sender
		Player player = (Player) sender;

		// If there's no argument, then we open the PlayerGui so that the user can choose which player to colorate.
		if (args.length == 0) {
			PlayerGui gui = new PlayerGui(Main.players, player);
			gui.open();
			return true;
		}

		Colorboard board;

		//
		if (Main.getPlayerBoard(player) == null) {
			board = new Colorboard(player);
			Main.colors.add(board);
		} else {
			board = Main.getPlayerBoard(player);
		}

		/*  Now, we iterate over all the arguments, so that the user can type, for example : 
		*
		* `/color Alice Bob Majory`
		*
		* And then choose the color, to colorate many users in the same command (useful for coloring all the werwolves for example)
		*/
		List<Player> targets = new ArrayList<>();

		for (String arg : args) {
			Player target = Main.getPlayer(arg);

			if (target != null) {
				targets.add(target);
			} else {
				player.sendMessage("§cLe joueur " + arg + " n'existe pas.");
			}
		}

		chooseColorGui gui = new chooseColorGui(board, targets);
		player.openInventory(gui.inv);
		
		return false;
	}

}
