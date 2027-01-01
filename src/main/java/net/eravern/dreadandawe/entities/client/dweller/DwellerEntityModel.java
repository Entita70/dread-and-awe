package net.eravern.dreadandawe.entities.client.dweller;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.DwellerEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class DwellerEntityModel<T extends DwellerEntity> extends HierarchicalModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "dweller"), "main");
	private final ModelPart root;
	private final ModelPart mob;
	private final ModelPart arms;
	private final ModelPart r_arm;
	private final ModelPart l_arm;
	private final ModelPart crystal;
	private final ModelPart legs;
	private final ModelPart r_leg;
	private final ModelPart l_leg;
	private final ModelPart body;
	private final ModelPart top;

	public DwellerEntityModel(ModelPart root) {
		this.root = root.getChild("root");
		this.mob = this.root.getChild("mob");
		this.arms = this.mob.getChild("arms");
		this.r_arm = this.arms.getChild("r_arm");
		this.l_arm = this.arms.getChild("l_arm");
		this.crystal = this.l_arm.getChild("crystal");
		this.legs = this.mob.getChild("legs");
		this.r_leg = this.legs.getChild("r_leg");
		this.l_leg = this.legs.getChild("l_leg");
		this.body = this.mob.getChild("body");
		this.top = this.body.getChild("top");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition arms = mob.addOrReplaceChild("arms", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition r_arm = arms.addOrReplaceChild("r_arm", CubeListBuilder.create(), PartPose.offset(-6.0F, -21.0F, 0.0F));

		PartDefinition cube_r1 = r_arm.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(54, 19).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.2182F));

		PartDefinition l_arm = arms.addOrReplaceChild("l_arm", CubeListBuilder.create().texOffs(48, 0).addBox(-1.0F, 2.0F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, -22.0F, 0.0F));

		PartDefinition cube_r2 = l_arm.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 28).addBox(-2.0F, -3.0F, -4.0F, 7.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition crystal = l_arm.addOrReplaceChild("crystal", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r3 = crystal.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(24, 59).addBox(-1.0F, -5.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -2.0F, 3.0F, -0.6527F, 0.0692F, 0.4895F));

		PartDefinition cube_r4 = crystal.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 59).addBox(-1.0F, -6.0F, -2.0F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -3.0F, 2.0F, 0.0F, 0.0F, 0.4363F));

		PartDefinition legs = mob.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition r_leg = legs.addOrReplaceChild("r_leg", CubeListBuilder.create().texOffs(24, 45).addBox(-3.0F, -1.0F, -3.0F, 5.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, -7.0F, 0.0F));

		PartDefinition l_leg = legs.addOrReplaceChild("l_leg", CubeListBuilder.create().texOffs(46, 45).addBox(-3.0F, -1.0F, -3.0F, 5.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, -7.0F, 0.0F));

		PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -5.0F, -6.0F, 12.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -19.0F, 0.0F));

		PartDefinition top = body.addOrReplaceChild("top", CubeListBuilder.create().texOffs(0, 59).addBox(-6.0F, -29.0F, -6.0F, 12.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(30, 28).addBox(6.0F, -29.0F, -6.0F, 0.0F, 5.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(0, 42).addBox(-6.0F, -29.0F, -6.0F, 0.0F, 5.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(54, 38).addBox(-6.0F, -29.0F, 6.0F, 12.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 19.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(DwellerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		this.animateWalk(DwellerEntityAnimations.RUN, limbSwing, limbSwingAmount, 2.0f, 2f);
		this.animate(entity.idleAnimationState, DwellerEntityAnimations.IDLE, ageInTicks, 1f);
		this.animate(entity.attackingAnimationState, DwellerEntityAnimations.ATTACK, ageInTicks, 1f);
		this.animate(entity.summoningAnimationState, DwellerEntityAnimations.SUMMON, ageInTicks, 1f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
	}

	@Override
	public ModelPart root() {
		return root;
	}
}