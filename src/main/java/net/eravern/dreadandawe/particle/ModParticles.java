package net.eravern.dreadandawe.particle;

import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, DreadAndAwe.MODID);


    public static final Supplier<SimpleParticleType> UMBRA = PARTICLES.register("umbra",
            () -> new SimpleParticleType(true));

    public static final Supplier<SimpleParticleType> SHADOW = PARTICLES.register("shadow",
            () -> new SimpleParticleType(true));

    public static final Supplier<SimpleParticleType> CURIOSIUM = PARTICLES.register("curiosium",
            () -> new SimpleParticleType(true));

    public static void registerParticles(IEventBus eventBus){
        PARTICLES.register(eventBus);
    }

}