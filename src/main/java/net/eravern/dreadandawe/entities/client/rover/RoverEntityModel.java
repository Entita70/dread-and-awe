package net.eravern.dreadandawe.entities.client.rover;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.RoverEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class RoverEntityModel <T extends RoverEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "rover"), "main");


    private final ModelPart root;
    private final ModelPart mob;
    private final ModelPart body;
    private final ModelPart wheels;
    private final ModelPart wheel1;
    private final ModelPart wheel2;
    private final ModelPart wheel3;
    private final ModelPart wheel4;

    public RoverEntityModel(ModelPart root) {
        this.root = root.getChild("root");
        this.mob = this.root.getChild("mob");
        this.body = this.mob.getChild("body");
        this.wheels = this.mob.getChild("wheels");
        this.wheel1 = this.wheels.getChild("wheel1");
        this.wheel2 = this.wheels.getChild("wheel2");
        this.wheel3 = this.wheels.getChild("wheel3");
        this.wheel4 = this.wheels.getChild("wheel4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -2.0F, -9.0F, 18.0F, 4.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.0F));

        PartDefinition wheels = mob.addOrReplaceChild("wheels", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 0.0F));

        PartDefinition wheel1 = wheels.addOrReplaceChild("wheel1", CubeListBuilder.create().texOffs(0, 22).addBox(-2.0F, -3.0F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-9.0F, 0.0F, -5.0F));

        PartDefinition wheel2 = wheels.addOrReplaceChild("wheel2", CubeListBuilder.create().texOffs(16, 22).addBox(0.0F, -3.0F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(9.0F, 0.0F, -5.0F));

        PartDefinition wheel3 = wheels.addOrReplaceChild("wheel3", CubeListBuilder.create().texOffs(32, 22).addBox(-2.0F, -3.0F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-9.0F, 0.0F, 5.0F));

        PartDefinition wheel4 = wheels.addOrReplaceChild("wheel4", CubeListBuilder.create().texOffs(0, 34).addBox(0.0F, -3.0F, -3.0F, 2.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(9.0F, 0.0F, 5.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }




    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animateWalk(RoverEntityAnimations.ROLL, limbSwing*2, limbSwingAmount*2, 2.5f, 2f);
        this.animate(entity.idleAnimationState, RoverEntityAnimations.IDLE, ageInTicks, 1f);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
