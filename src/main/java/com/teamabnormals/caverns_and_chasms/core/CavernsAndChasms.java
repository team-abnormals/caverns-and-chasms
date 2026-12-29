package com.teamabnormals.caverns_and_chasms.core;

import com.teamabnormals.blueprint.core.util.CompatUtil;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import com.teamabnormals.caverns_and_chasms.common.block.entity.StorageDuctBlockEntity;
import com.teamabnormals.caverns_and_chasms.common.network.GrazerJumpPayload;
import com.teamabnormals.caverns_and_chasms.common.network.OpenStorageDuctPayload;
import com.teamabnormals.caverns_and_chasms.common.network.SpinelBoomPayload;
import com.teamabnormals.caverns_and_chasms.common.network.UpdateAttachedRatsPayload;
import com.teamabnormals.caverns_and_chasms.common.network.bone_flute.BoneFluteAttackPayload;
import com.teamabnormals.caverns_and_chasms.common.network.bone_flute.BoneFluteMovePayload;
import com.teamabnormals.caverns_and_chasms.common.network.bone_flute.BoneFluteRecallPayload;
import com.teamabnormals.caverns_and_chasms.common.network.bone_flute.BoneFluteSitPayload;
import com.teamabnormals.caverns_and_chasms.core.data.client.CCBlockStateProvider;
import com.teamabnormals.caverns_and_chasms.core.data.client.CCItemModelProvider;
import com.teamabnormals.caverns_and_chasms.core.data.client.CCSpriteSourceProvider;
import com.teamabnormals.caverns_and_chasms.core.data.server.*;
import com.teamabnormals.caverns_and_chasms.core.data.server.tags.*;
import com.teamabnormals.caverns_and_chasms.core.other.*;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCArmorMaterials;
import com.teamabnormals.caverns_and_chasms.core.registry.*;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRecipes.CCRecipeSerializers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRecipes.CCRecipeTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCStructureTypes.CCStructurePieceTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.helper.CCBlockSubRegistryHelper;
import com.teamabnormals.caverns_and_chasms.core.registry.helper.CCItemSubRegistryHelper;
import com.teamabnormals.caverns_and_chasms.integration.farmersdelight.FDIntegration;
import com.teamabnormals.caverns_and_chasms.integration.vanillabackport.VBIntegration;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities.ItemHandler;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.CompletableFuture;

@Mod(CavernsAndChasms.MOD_ID)
public class CavernsAndChasms {
	public static final String MOD_ID = "caverns_and_chasms";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID.toUpperCase());
	public static final RegistryHelper REGISTRY_HELPER = RegistryHelper.create(MOD_ID, helper -> {
		helper.putSubHelper(Registries.BLOCK, new CCBlockSubRegistryHelper(helper));
		helper.putSubHelper(Registries.ITEM, new CCItemSubRegistryHelper(helper));
	});

	public CavernsAndChasms(IEventBus bus, ModContainer container) {
		CCDataProcessors.registerTrackedData();

		CCBlocks.BLOCKS.register(bus);
		CCItems.ITEMS.register(bus);
		CCArmorMaterials.ARMOR_MATERIALS.register(bus);
		CCEntityTypes.ENTITY_TYPES.register(bus);
		CCBlockEntityTypes.HELPER.register(bus);
		CCSoundEvents.SOUNDS.register(bus);
		CCDataComponents.DATA_COMPONENTS.register(bus);
		CCAttributes.ATTRIBUTES.register(bus);
		CCMobEffects.POTIONS.register(bus);
		CCMobEffects.MOB_EFFECTS.register(bus);
		CCFeatures.FEATURES.register(bus);
		CCStructureTypes.STRUCTURE_TYPES.register(bus);
		CCStructurePieceTypes.STRUCTURE_PIECE_TYPES.register(bus);
		CCParticleTypes.PARTICLE_TYPES.register(bus);
		CCRecipeSerializers.RECIPE_SERIALIZERS.register(bus);
		CCRecipeTypes.RECIPE_TYPES.register(bus);
		CCPlacementModifierTypes.PLACEMENT_MODIFIER_TYPES.register(bus);
		CCMenuTypes.MENUS.register(bus);
		CCInstruments.INSTRUMENTS.register(bus);
		CCGameEvents.GAME_EVENTS.register(bus);
		CCPoiTypes.POI_TYPES.register(bus);
		CCDecoratedPotPatterns.DECORATED_POT_PATTERNS.register(bus);
		CCEnchantmentEffects.COMPONENTS.register(bus);
		CCCriteriaTriggers.TRIGGERS.register(bus);
		CCCriteriaTriggers.ENTITY_SUB_PREDICATE_TYPES.register(bus);
		CCConditionSerializers.CONDITION_SERIALIZERS.register(bus);
		CCDataSerializers.DATA_SERIALIZERS.register(bus);

		NeoForgeMod.enableMergedAttributeTooltips();

		bus.addListener((ModConfigEvent event) -> {
			final ModConfig config = event.getConfig();
			if (config.getSpec() == CCConfig.COMMON_SPEC) {
				CCConfig.COMMON.load();
			}
		});

		bus.addListener(this::registerPayloadHandlers);
		bus.addListener(this::registerCapabilities);
		bus.addListener(CCRegistries::registerRegistries);

		bus.addListener(this::commonSetup);
		bus.addListener(this::clientSetup);
		bus.addListener(this::dataSetup);

		container.registerConfig(ModConfig.Type.COMMON, CCConfig.COMMON_SPEC);
		container.registerConfig(ModConfig.Type.CLIENT, CCConfig.CLIENT_SPEC);


		if (CompatUtil.farmersDelight()) bus.register(FDIntegration.class);
		if (CompatUtil.vanillaBackport()) bus.register(VBIntegration.class);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(CCCompat::registerCompat);
	}

	private void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(CCClientCompat::registerClientCompat);
	}

	private void dataSetup(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		CompletableFuture<Provider> provider = event.getLookupProvider();
		ExistingFileHelper helper = event.getExistingFileHelper();

		boolean server = event.includeServer();

		CCDatapackProvider datapackEntries = new CCDatapackProvider(output, provider);
		generator.addProvider(server, datapackEntries);
		provider = datapackEntries.getRegistryProvider();

		CCBlockTagsProvider blockTags = new CCBlockTagsProvider(output, provider, helper);
		generator.addProvider(server, blockTags);
		generator.addProvider(server, new CCItemTagsProvider(output, provider, blockTags.contentsGetter(), helper));
		generator.addProvider(server, new CCEntityTypeTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCMobEffectTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCBiomeTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCPaintingVariantTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCBannerPatternTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCInstrumentTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCGameEventTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCDamageTypeTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCTrimMaterialTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCStructureTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCEnchantmentTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCArmorMaterialTagsProvider(output, provider, helper));
		generator.addProvider(server, new CCDataMapProvider(output, provider));
		generator.addProvider(server, new CCRecipeProvider(output, provider));
		generator.addProvider(server, new CCLootTableProvider(output, provider));
		generator.addProvider(server, new CCDataRemolderProvider(output, provider));
		generator.addProvider(server, CCAdvancementProvider.create(output, provider, helper));

		boolean client = event.includeClient();
		generator.addProvider(client, new CCItemModelProvider(output, helper));
		generator.addProvider(client, new CCBlockStateProvider(output, helper));
		generator.addProvider(client, new CCSpriteSourceProvider(output, provider, helper));
		//generator.addProvider(client, new CCLanguageProvider(generator));
	}

	private void registerPayloadHandlers(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar("1");
		registrar.playToServer(GrazerJumpPayload.TYPE, GrazerJumpPayload.STREAM_CODEC, GrazerJumpPayload::handle);
		registrar.playToServer(BoneFluteAttackPayload.TYPE, BoneFluteAttackPayload.STREAM_CODEC, BoneFluteAttackPayload::handle);
		registrar.playToServer(BoneFluteMovePayload.TYPE, BoneFluteMovePayload.STREAM_CODEC, BoneFluteMovePayload::handle);
		registrar.playToServer(BoneFluteRecallPayload.TYPE, BoneFluteRecallPayload.STREAM_CODEC, BoneFluteRecallPayload::handle);
		registrar.playToServer(BoneFluteSitPayload.TYPE, BoneFluteSitPayload.STREAM_CODEC, BoneFluteSitPayload::handle);

		registrar.playToClient(SpinelBoomPayload.TYPE, SpinelBoomPayload.STREAM_CODEC, SpinelBoomPayload::handle);
		registrar.playToClient(OpenStorageDuctPayload.TYPE, OpenStorageDuctPayload.STREAM_CODEC, OpenStorageDuctPayload::handle);
		registrar.playToClient(UpdateAttachedRatsPayload.TYPE, UpdateAttachedRatsPayload.STREAM_CODEC, UpdateAttachedRatsPayload::handle);
	}

	private void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(ItemHandler.BLOCK, CCBlockEntityTypes.STORAGE_DUCT.get(), StorageDuctBlockEntity::getCapability);
		event.registerBlockEntity(ItemHandler.BLOCK, CCBlockEntityTypes.TOOLBOX.get(), SidedInvWrapper::new);
		event.registerBlockEntity(ItemHandler.BLOCK, CCBlockEntityTypes.SPLURTER.get(), (container, side) -> new InvWrapper(container));
		event.registerBlockEntity(ItemHandler.BLOCK, CCBlockEntityTypes.SCATTERER.get(), (container, side) -> new InvWrapper(container));
	}

	public static ResourceLocation location(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
