package net.eravern.dreadandawe.entities.client.scoundrel;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.client.scuttler.ScuttlerEntityAnimations;
import net.eravern.dreadandawe.entities.entities.ScoundrelEntity;
import net.eravern.dreadandawe.entities.entities.ScuttlerEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class ScoundrelEntityModel<T extends ScoundrelEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "scoundrel"), "main");

    private final ModelPart root;
    private final ModelPart mob;
    private final ModelPart body;
    private final ModelPart eyes;
    private final ModelPart mouth;
    private final ModelPart jaw1;
    private final ModelPart jaw2;
    private final ModelPart shell;
    private final ModelPart legs;
    private final ModelPart right_legs;
    private final ModelPart right_leg1;
    private final ModelPart right_leg2;
    private final ModelPart left_legs;
    private final ModelPart left_leg1;
    private final ModelPart left_leg2;

    public ScoundrelEntityModel(ModelPart root) {
        this.root = root.getChild("root");
        this.mob = this.root.getChild("mob");
        this.body = this.mob.getChild("body");
        this.eyes = this.body.getChild("eyes");
        this.mouth = this.body.getChild("mouth");
        this.jaw1 = this.mouth.getChild("jaw1");
        this.jaw2 = this.mouth.getChild("jaw2");
        this.shell = this.mob.getChild("shell");
        this.legs = this.mob.getChild("legs");
        this.right_legs = this.legs.getChild("right_legs");
        this.right_leg1 = this.right_legs.getChild("right_leg1");
        this.right_leg2 = this.right_legs.getChild("right_leg2");
        this.left_legs = this.legs.getChild("left_legs");
        this.left_leg1 = this.left_legs.getChild("left_leg1");
        this.left_leg2 = this.left_legs.getChild("left_leg2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 28).addBox(-5.0F, -8.0F, -6.0F, 10.0F, 5.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(44, 28).addBox(-5.0F, -12.0F, -2.0F, 10.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition eyes = body.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(38, 45).addBox(-4.0F, -7.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(38, 52).addBox(2.0F, -7.0F, 0.0F, 2.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, -6.0F, -0.4363F, 0.0F, 0.0F));

        PartDefinition mouth = body.addOrReplaceChild("mouth", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -5.0F));

        PartDefinition jaw1 = mouth.addOrReplaceChild("jaw1", CubeListBuilder.create().texOffs(24, 45).addBox(-1.0F, -2.0F, -3.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 0.0F, 0.0F));

        PartDefinition jaw2 = mouth.addOrReplaceChild("jaw2", CubeListBuilder.create().texOffs(24, 52).addBox(-2.0F, -2.0F, -3.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 0.0F, 0.0F));

        PartDefinition shell = mob.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(58, 4).addBox(-15.0F, -12.0F, 4.0F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(42, 4).addBox(7.0F, -12.0F, 4.0F, 8.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 1.0F));

        PartDefinition cube_r1 = shell.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -11.0F, -8.0F, 14.0F, 14.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, 3.0F, -0.5236F, 0.0F, 0.0F));

        PartDefinition legs = mob.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition right_legs = legs.addOrReplaceChild("right_legs", CubeListBuilder.create(), PartPose.offset(5.0F, -4.0F, 0.0F));

        PartDefinition right_leg1 = right_legs.addOrReplaceChild("right_leg1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r2 = right_leg1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 46).addBox(0.0F, 0.0F, -6.0F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition right_leg2 = right_legs.addOrReplaceChild("right_leg2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = right_leg2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(50, 46).addBox(0.0F, 0.0F, -6.0F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, -0.8727F));

        PartDefinition left_legs = legs.addOrReplaceChild("left_legs", CubeListBuilder.create(), PartPose.offset(-5.0F, -4.0F, 0.0F));

        PartDefinition left_leg1 = left_legs.addOrReplaceChild("left_leg1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r4 = left_leg1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(6, 51).addBox(0.0F, 0.0F, -6.0F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

        PartDefinition left_leg2 = left_legs.addOrReplaceChild("left_leg2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r5 = left_leg2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(6, 51).addBox(0.0F, 0.0F, 0.0F, 0.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.mob.getChild("shell").visible = entity.isShelled();
        this.animateWalk(ScuttlerEntityAnimations.WALK, limbSwing*2, limbSwingAmount*2, 3.5f, 2f);
        this.animate(entity.idleAnimationState, ScuttlerEntityAnimations.IDLE, ageInTicks, 1f);
        this.animate(entity.attackingAnimationState, ScuttlerEntityAnimations.ATTACK, ageInTicks, 1f);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}