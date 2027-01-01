package net.eravern.dreadandawe.entities.client.dweller_sprout;// Made with Blockbench 5.1.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.entities.entities.DwellerSproutEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class DwellerSproutEntityModel<T extends DwellerSproutEntity> extends HierarchicalModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "dweller_sprout"), "main");
	private final ModelPart root;
	private final ModelPart mob;
	private final ModelPart body;
	private final ModelPart crystals;
	private final ModelPart top;
	private final ModelPart legs;
	private final ModelPart r_leg;
	private final ModelPart l_leg;

	public DwellerSproutEntityModel(ModelPart root) {
		this.root = root.getChild("root");
		this.mob = this.root.getChild("mob");
		this.body = this.mob.getChild("body");
		this.crystals = this.body.getChild("crystals");
		this.top = this.body.getChild("top");
		this.legs = this.mob.getChild("legs");
		this.r_leg = this.legs.getChild("r_leg");
		this.l_leg = this.legs.getChild("l_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition mob = root.addOrReplaceChild("mob", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = mob.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.0F, -3.0F, 8.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition crystals = body.addOrReplaceChild("crystals", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition cube_r1 = crystals.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(12, 12).addBox(-1.0F, -6.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -8.0F, 0.0F, 0.3011F, -0.0522F, -0.7061F));

		PartDefinition cube_r2 = crystals.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 12).addBox(-1.0F, -6.0F, -1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.8727F));

		PartDefinition top = body.addOrReplaceChild("top", CubeListBuilder.create().texOffs(16, 29).addBox(-4.0F, -13.0F, -3.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(0, 29).addBox(-4.0F, -13.0F, 3.0F, 8.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(20, 19).addBox(4.0F, -13.0F, -3.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(20, 21).addBox(-4.0F, -13.0F, -3.0F, 0.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 8.0F, 0.0F));

		PartDefinition legs = mob.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition r_leg = legs.addOrReplaceChild("r_leg", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -4.0F, 0.0F));

		PartDefinition l_leg = legs.addOrReplaceChild("l_leg", CubeListBuilder.create().texOffs(8, 22).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	

	@Override
	public void setupAnim(DwellerSproutEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	this.root().getAllParts().forEach(ModelPart::resetPose);

	this.animateWalk(DwellerSproutEntityAnimations.WALK, limbSwing, limbSwingAmount, 1.5f, 2f);
	this.animate(entity.idleAnimationState, DwellerSproutEntityAnimations.IDLE, ageInTicks, 1f);
	this.animate(entity.attackingAnimationState, DwellerSproutEntityAnimations.ATTACK, ageInTicks, 1f);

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