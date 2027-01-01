package net.eravern.dreadandawe.entities.client.peakback;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.client.licker.LickerEntityAnimations;
import net.eravern.dreadandawe.entities.entities.PeakbackEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.jetbrains.annotations.NotNull;

public class PeakbackEntityModel <T extends PeakbackEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "peakback"), "main");


    private final ModelPart root;
    private final ModelPart mob;
    private final ModelPart body;
    private final ModelPart face;
    private final ModelPart brow;
    private final ModelPart eye;
    private final ModelPart peak;
    private final ModelPart legs;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg3;
    private final ModelPart leg4;

    public PeakbackEntityModel(ModelPart root) {
        this.root = root.getChild("root");
        this.mob = this.root.getChild("mob");
        this.body = this.mob.getChild("body");
        this.face = this.body.getChild("face");
        this.brow = this.face.getChild("brow");
        this.eye = this.face.getChild("eye");
        this.peak = this.body.getChild("peak");
        this.legs = this.mob.getChild("legs");
        this.leg1 = this.legs.getChild("leg1");
        this.leg2 = this.legs.getChild("leg2");
        this.leg3 = this.legs.getChild("leg3");
        this.leg4 = this.legs.getChild("leg4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, -19.0F, -17.0F, 26.0F, 25.0F, 34.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -15.0F, 0.0F));

        PartDefinition face = body.addOrReplaceChild("face", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -17.0F));

        PartDefinition brow = face.addOrReplaceChild("brow", CubeListBuilder.create().texOffs(0, 59).addBox(-10.0F, -2.0F, -3.0F, 21.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

        PartDefinition eye = face.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(48, 108).addBox(-6.0F, -4.0F, -1.0F, 13.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -1.0F));

        PartDefinition peak = body.addOrReplaceChild("peak", CubeListBuilder.create().texOffs(64, 83).addBox(-3.0F, -17.0F, -4.0F, 7.0F, 18.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -21.0F, 0.0F));

        PartDefinition cube_r1 = peak.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 107).addBox(-3.0F, -14.0F, -2.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 1.0F, 0.0F, -0.7339F, 0.4937F, 0.1727F));

        PartDefinition cube_r2 = peak.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(92, 83).addBox(-3.0F, -14.0F, -2.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, -0.5236F, 0.0F, -0.5236F));

        PartDefinition cube_r3 = peak.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(92, 104).addBox(-3.0F, -14.0F, -2.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -3.0F, 0.844F, -0.2446F, -0.463F));

        PartDefinition cube_r4 = peak.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 91).addBox(-3.0F, -14.0F, -2.0F, 6.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 2.0F, -3.0F, 0.1932F, -0.6414F, 0.4684F));

        PartDefinition legs = mob.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg1 = legs.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(48, 59).addBox(-9.0F, -4.0F, -5.0F, 7.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(-11.0F, -11.0F, -9.0F));

        PartDefinition leg2 = legs.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(0, 67).addBox(2.0F, -4.0F, -5.0F, 7.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(11.0F, -11.0F, -9.0F));

        PartDefinition leg3 = legs.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(80, 59).addBox(-9.0F, -4.0F, -3.0F, 7.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(-11.0F, -11.0F, 7.0F));

        PartDefinition leg4 = legs.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(32, 83).addBox(2.0F, -4.0F, -3.0F, 7.0F, 15.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(11.0F, -11.0F, 7.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }


    @Override
    public @NotNull ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animateWalk(PeakbackEntityAnimations.WALK, limbSwing*2, limbSwingAmount*2, 2.5f, 2f);
        this.animate(entity.idleAnimationState, PeakbackEntityAnimations.IDLE, ageInTicks, 1f);
        this.animate(entity.attackingAnimationState, PeakbackEntityAnimations.ATTACK, ageInTicks, 1f);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
