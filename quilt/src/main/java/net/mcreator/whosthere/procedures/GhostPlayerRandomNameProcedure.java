package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;

public class GhostPlayerRandomNameProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		net.mcreator.whosthere.network.EntityPersistentData.get(entity).putDouble("first_name", (Mth.nextInt(RandomSource.create(), 1, 21)));
		net.mcreator.whosthere.network.EntityPersistentData.get(entity).putDouble("second_name", (Mth.nextInt(RandomSource.create(), 1, 20)));
		if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") > 0 && net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") > 0) {
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 1) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "xXMinecraft");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 2) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "xXDemon");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 3) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "xXPvP");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 4) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Behind");
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "You");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 5) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "BLO0DY");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 6) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "666");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 7) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "XYZ");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 8) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Nya");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 9) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "xXPro");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 10) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "MasteR");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 11) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Slayer");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 12) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "xXSlayer");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 13) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Im");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 14) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Qwerty");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 14) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "See");
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "You");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 15) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "H3LL");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 16) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "GatEK33PeR");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 17) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "GatEK33PeR");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 18) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "MC");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 19) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "H0ly");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 20) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Whispering");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") == 21) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "Wh1sp3r1ng");
			}
		} else {
			net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("first_name_text", "863");
		}
		if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("first_name") > 0 && net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") > 0) {
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 1) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "MinecraftXx");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 2) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Slay3rXx");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 3) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "MasterXx");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 5) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "863");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 6) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "666");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 7) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "35");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 8) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "King");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 9) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "MC");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 10) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Ass4ss1n");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 11) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "R3ap3R");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 12) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Xx");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 13) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "B0O");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 14) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "153");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 15) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "H3LL");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 16) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "GatEK33PeR");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 17) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "P0ly");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 18) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Blocky");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 19) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "H0ly");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 20) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Holl0w");
			}
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("second_name") == 21) {
				net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "Jump3r");
			}
		} else {
			net.mcreator.whosthere.network.EntityPersistentData.get(entity).putString("second_name_text", "153");
		}
		entity.setCustomName(Component.literal((net.mcreator.whosthere.network.EntityPersistentData.get(entity).getString("first_name_text") + "" + net.mcreator.whosthere.network.EntityPersistentData.get(entity).getString("second_name_text"))));
	}
}
