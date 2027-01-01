package net.eravern.dreadandawe.entities.client.licker;

import net.eravern.dreadandawe.entities.client.dweller.DwellerEntityAnimations;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.eravern.dreadandawe.entities.entities.LickerEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class LickerEntityModel<T extends LickerEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "licker"), "main");

    private final ModelPart root;
    private final ModelPart mob;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart head;
    private final ModelPart antennae;
    private final ModelPart tongue;
    private final ModelPart beak;
    private final ModelPart legs;
    private final ModelPart leg4;
    private final ModelPart leg3;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg5;
    private final ModelPart leg6;

    public LickerEntityModel(ModelPart root) {
        this.root = root.getChild("root");
        this.mob = this.root.getChild("mob");
        this.body = this.mob.getChild("body");
        this.tail = this.body.getChild("tail");
        this.head = this.mob.getChild("head");
        this.antennae = this.head.getChild("antennae");
        this.tongue = this.head.getChild("tongue");
        this.beak = this.head.getChild("beak");
        this.legs = this.mob.getChild("legs");
        this.leg4 = this.legs.getChild("leg4");
        this.leg3 = this.legs.getChild("leg3");
        this.leg1 = this.legs.getChild("leg1");
        this.leg2 = this.legs.getChild("leg2");
        this.leg5 = this.legs.getChild("leg5");
        this.leg6 = this.legs.getChild("leg6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -7.0F, -12.0F, 14.0F, 12.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(42, 36).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, 12.0F, -1.0036F, 0.0F, 0.0F));

        PartDefinition head = mob.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 36).addBox(-6.0F, -8.0F, -10.0F, 12.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -13.0F, -11.0F));

        PartDefinition antennae = head.addOrReplaceChild("antennae", CubeListBuilder.create().texOffs(68, 50).addBox(-4.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(50, 71).addBox(2.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, -4.0F));

        PartDefinition tongue = head.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(36, 71).addBox(-3.0F, 0.0F, -1.0F, 6.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -10.0F));

        PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(42, 50).addBox(-4.0F, -2.0F, -5.0F, 8.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -10.0F));

        PartDefinition legs = mob.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0F, 0.0F));

        PartDefinition leg4 = legs.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(54, 58).addBox(-3.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -1.0F, -7.0F));

        PartDefinition leg3 = legs.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(36, 58).addBox(-3.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -1.0F, 0.0F));

        PartDefinition leg1 = legs.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 54).addBox(-3.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -1.0F, 7.0F));

        PartDefinition leg2 = legs.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(18, 54).addBox(-2.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -1.0F, 7.0F));

        PartDefinition leg5 = legs.addOrReplaceChild("leg5", CubeListBuilder.create().texOffs(0, 67).addBox(-2.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -1.0F, 0.0F));

        PartDefinition leg6 = legs.addOrReplaceChild("leg6", CubeListBuilder.create().texOffs(18, 67).addBox(-2.0F, -2.0F, -2.0F, 5.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, -1.0F, -7.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.head.xRot = headPitch * (float) (Math.PI / 180.0);
        this.head.yRot = netHeadYaw * (float) (Math.PI / 180.0);
        this.animateWalk(LickerEntityAnimations.WALK, limbSwing*2, limbSwingAmount*2, 3.0f, 2f);
        this.animate(entity.idleAnimationState, LickerEntityAnimations.IDLE, ageInTicks, 1f);
        this.animate(entity.lickAnimationState, LickerEntityAnimations.LICK, ageInTicks, 1f);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public @NotNull ModelPart root() {
        return root;
    }


}