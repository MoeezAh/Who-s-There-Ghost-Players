package net.mcreator.whosthere.network;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;

public final class EntityPersistentData {
    private static final Map<Entity, CompoundTag> DATA = Collections.synchronizedMap(new WeakHashMap<>());
    private static final String SAVE_KEY = "whos_there:entity_data";

    private EntityPersistentData() {}

    public static CompoundTag get(Entity entity) {
        return DATA.computeIfAbsent(entity, key -> new CompoundTag());
    }

    public static void save(Entity entity, CompoundTag tag) {
        CompoundTag data = DATA.get(entity);
        if (data != null && !data.isEmpty())
            tag.put(SAVE_KEY, data.copy());
    }

    public static void load(Entity entity, CompoundTag tag) {
        DATA.put(entity, tag.getCompound(SAVE_KEY).copy());
    }
}
