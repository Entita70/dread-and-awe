package net.eravern.dreadandawe.features.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class UmbraColonyConfiguration implements FeatureConfiguration {
    public static final Codec<UmbraColonyConfiguration> CODEC = RecordCodecBuilder.create(
            pla -> pla.group(
                            Codec.intRange(0, 32).fieldOf("height").forGetter(a1 -> a1.height),
                            Codec.intRange(0, 32).fieldOf("randheight").forGetter(a2 -> a2.randheight),
                            Codec.intRange(0, 12).fieldOf("branches").forGetter(a3 -> a3.branches),
                            Codec.intRange(0, 24).fieldOf("max_branch_length").forGetter(a4 -> a4.max_branch_length),
                            Codec.intRange(0, 32).fieldOf("max_corals").forGetter(a5 -> a5.max_corals)

                    )
                    .apply(pla, UmbraColonyConfiguration::new)
    );
    public final int height;
    public final int randheight;
    public final int branches;
    public final int max_branch_length;
    public final int max_corals;

    public UmbraColonyConfiguration(int height, int randheight, int branches, int max_branch_length, int max_corals){
        this.height = height;
        this.randheight = randheight;
        this.branches = branches;
        this.max_branch_length = max_branch_length;
        this.max_corals = max_corals;
    }

}
