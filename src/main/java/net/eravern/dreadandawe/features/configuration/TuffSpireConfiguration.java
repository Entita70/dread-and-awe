package net.eravern.dreadandawe.features.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class TuffSpireConfiguration implements FeatureConfiguration {
    public static final Codec<TuffSpireConfiguration> CODEC = RecordCodecBuilder.create(
            pla -> pla.group(
                            Codec.intRange(0, 64).fieldOf("height").forGetter(a1 -> a1.height)


                    )
                    .apply(pla, TuffSpireConfiguration::new)
    );
    public final int height;


    public TuffSpireConfiguration(int height){
        this.height = height;

    }

}
