package net.eravern.dreadandawe.datagen;

import net.eravern.dreadandawe.DreadAndAwe;
import net.eravern.dreadandawe.blocks.ModBlocks;
import net.eravern.dreadandawe.items.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.LinkedHashMap;

public class ModItemModelsProviders extends ItemModelProvider {
    private static final LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    public ModItemModelsProviders(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, DreadAndAwe.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        wall(ModBlocks.COBBLED_MOONSTONE_WALL, ModBlocks.COBBLED_MOONSTONE);
        wall(ModBlocks.MOONSTONE_WALL, ModBlocks.MOONSTONE);
        wall(ModBlocks.MOONSTONE_TILES_WALL, ModBlocks.MOONSTONE_TILES);
        wall(ModBlocks.LUNAR_DEEPSTONE_WALL, ModBlocks.LUNAR_DEEPSTONE);
        wall(ModBlocks.LUNAR_DEEPSTONE_BRICKS_WALL, ModBlocks.LUNAR_DEEPSTONE_BRICKS);
        wall(ModBlocks.MUDROCK_WALL, ModBlocks.MUDROCK);


        fence(ModBlocks.UMBRA_FENCE, ModBlocks.UMBRA_PLANKS);
        button(ModBlocks.UMBRA_BUTTON, ModBlocks.UMBRA_PLANKS);
        basicItem(ModItems.UMBRA_DOOR.get());

        trimmedArmorItem(ModItems.VIOLET_OPAL_HELMET);
        trimmedArmorItem(ModItems.VIOLET_OPAL_CHESTPLATE);
        trimmedArmorItem(ModItems.VIOLET_OPAL_LEGGINGS);
        trimmedArmorItem(ModItems.VIOLET_OPAL_BOOTS);
    }


    // Shoutout to El_Redstoniano for making this
    private void trimmedArmorItem(DeferredItem<Item> itemDeferredItem) {
        final String MOD_ID = DreadAndAwe.MODID; // Change this to your mod id

        if(itemDeferredItem.get() instanceof ArmorItem armorItem) {
            trimMaterials.forEach((trimMaterial, value) -> {
                float trimValue = value;

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = armorItem.toString();
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = ResourceLocation.parse(armorItemPath);
                ResourceLocation trimResLoc = ResourceLocation.parse(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = ResourceLocation.parse(currentTrimName);

                // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                // avoid an IllegalArgumentException
                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                // Trimmed armorItem files
                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc.getNamespace() + ":item/" + armorItemResLoc.getPath())
                        .texture("layer1", trimResLoc);

                // Non-trimmed armorItem file (normal variant)
                this.withExistingParent(itemDeferredItem.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc.getNamespace()  + ":item/" + trimNameResLoc.getPath()))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                ResourceLocation.fromNamespaceAndPath(MOD_ID,
                                        "item/" + itemDeferredItem.getId().getPath()));
            });
        }
    }


    public void fence(DeferredBlock<FenceBlock> fence, DeferredBlock<?> baseBlock) {
        this.withExistingParent(fence.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "block/" + baseBlock.getId().getPath()));
    }

    public void button(DeferredBlock<ButtonBlock> button, DeferredBlock<?> baseBlock) {
        this.withExistingParent(button.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "block/" + baseBlock.getId().getPath()));
    }

    public void wall(DeferredBlock<WallBlock> wall, DeferredBlock<?> baseBlock) {
        this.withExistingParent(wall.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(DreadAndAwe.MODID, "block/" + baseBlock.getId().getPath()));
    }
}
