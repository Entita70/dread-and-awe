package net.eravern.dreadandawe.damage_types;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class ModDamageTypes {

    public static final ResourceKey<DamageType> SPROUT = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "sprout"));

    public static final ResourceKey<DamageType> SHADOW = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "shadow"));

    public static final ResourceKey<DamageType> STAKE = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "stake"));


    public static DamageSource create(Level level, ResourceKey<DamageType> type){
        return new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type));
    }

    public static DamageSource create(Level level, ResourceKey<DamageType> type, Entity causingEntity, Entity directEntity){
        return new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type), causingEntity, directEntity);
    }
}