package net.eravern.dreadandawe.features.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class LunaSaltPileConfiguration implements FeatureConfiguration {
    public static final Codec<LunaSaltPileConfiguration> CODEC = RecordCodecBuilder.create(
            pla -> pla.group(
                            Codec.intRange(0, 16).fieldOf("height").forGetter(a1 -> a1.height)


                    )
                    .apply(pla, LunaSaltPileConfiguration::new)
    );
    public final int height;


    public LunaSaltPileConfiguration(int height){
        this.height = height;

    }

}
