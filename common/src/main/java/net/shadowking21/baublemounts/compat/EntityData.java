package net.shadowking21.baublemounts.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
//? if >=26 {
/*import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
*///?}
//? if >=26.2
/*import net.minecraft.world.entity.EntitySpawnRequest;*/

import java.util.Optional;

public final class EntityData {

    public static CompoundTag save(Entity entity) {
        //? if >=26 {
        /*TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, entity.level().registryAccess());
        entity.save(output);
        return output.buildResult();
        *///?} else {
        CompoundTag tag = new CompoundTag();
        entity.save(tag);
        return tag;
        //?}
    }

    public static Optional<Entity> create(CompoundTag tag, Level level) {
        //? if >=26.2 {
        /*return EntityType.create(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), tag), level,
                new EntitySpawnRequest(EntitySpawnReason.LOAD, false));
        *///?} else if >=26 {
        /*return EntityType.create(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), tag), level,
                EntitySpawnReason.LOAD);
        *///?} else {
        return EntityType.create(tag, level);
        //?}
    }
}
