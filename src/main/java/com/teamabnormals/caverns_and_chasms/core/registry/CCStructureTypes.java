package com.teamabnormals.caverns_and_chasms.core.registry;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.teamabnormals.caverns_and_chasms.common.levelgen.structure.LushMineshaftPieces;
import com.teamabnormals.caverns_and_chasms.common.levelgen.structure.LushMineshaftStructure;
import com.teamabnormals.caverns_and_chasms.common.levelgen.structure.LushMineshaftStructure.Type;
import com.teamabnormals.caverns_and_chasms.common.levelgen.structure.TinMonolithPieces.TinMonolithPiece;
import com.teamabnormals.caverns_and_chasms.common.levelgen.structure.TinMonolithStructure;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.other.CCLootTables;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCBiomeTags;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.Structure.StructureSettings;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.pools.*;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool.Projection;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.rule.blockentity.AppendLoot;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class CCStructureTypes {
	public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, CavernsAndChasms.MOD_ID);

	public static final DeferredHolder<StructureType<?>, StructureType<TinMonolithStructure>> TIN_MONOLITH_TYPE = STRUCTURE_TYPES.register("tin_monolith", () -> () -> TinMonolithStructure.CODEC);
	public static final DeferredHolder<StructureType<?>, StructureType<LushMineshaftStructure>> LUSH_MINESHAFT = STRUCTURE_TYPES.register("lush_mineshaft", () -> () -> LushMineshaftStructure.CODEC);

	public static class CCStructurePieceTypes {
		public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECE_TYPES = DeferredRegister.create(Registries.STRUCTURE_PIECE, CavernsAndChasms.MOD_ID);

		public static final DeferredHolder<StructurePieceType, StructurePieceType> TIN_MONOLITH = register("tin_monolith", TinMonolithPiece::new);

		public static final DeferredHolder<StructurePieceType, StructurePieceType> MINE_SHAFT_CORRIDOR = register("mscorridor", LushMineshaftPieces.MineShaftCorridor::new);
		public static final DeferredHolder<StructurePieceType, StructurePieceType> MINE_SHAFT_CROSSING = register("mscrossing", LushMineshaftPieces.MineShaftCrossing::new);
		public static final DeferredHolder<StructurePieceType, StructurePieceType> MINE_SHAFT_ROOM = register("msroom", LushMineshaftPieces.MineShaftRoom::new);
		public static final DeferredHolder<StructurePieceType, StructurePieceType> MINE_SHAFT_STAIRS = register("msstairs", LushMineshaftPieces.MineShaftStairs::new);


		private static DeferredHolder<StructurePieceType, StructurePieceType> setFullContextPieceId(StructurePieceType pieceType, String pieceId) {
			return STRUCTURE_PIECE_TYPES.register(pieceId.toLowerCase(Locale.ROOT), () -> pieceType);
		}

		private static DeferredHolder<StructurePieceType, StructurePieceType> register(String key, StructurePieceType.ContextlessType type) {
			return setFullContextPieceId(type, key);
		}
	}

	public static class CCProcessorLists {
		public static final ResourceKey<StructureProcessorList> FORGE_ARCHAEOLOGY = createKey("forge_archaeology");

		public static void bootstrap(BootstrapContext<StructureProcessorList> context) {
			float legendary = 0.001F;
			float epic = 0.002F;
			float rare = 0.01F;
			float uncommon = 0.02F;
			float common = 0.04F;

			register(context, FORGE_ARCHAEOLOGY, ImmutableList.of(
					new RuleProcessor(ImmutableList.of(
							replaceGravelWith(CCBlocks.TURQUOISE_ORE.get(), legendary),

							replaceGravelWith(Blocks.IRON_BLOCK, epic),
							replaceGravelWith(Blocks.RAW_IRON_BLOCK, epic),
							replaceGravelWith(Blocks.COAL_BLOCK, epic),
							replaceGravelWith(Blocks.FURNACE, epic),
							replaceGravelWith(Blocks.BLAST_FURNACE, epic),

							replaceGravelWith(Blocks.INFESTED_STONE, rare),
							replaceGravelWith(CCBlocks.FLINT_BLOCK.get(), rare),
							archyLootProcessor(CCLootTables.FORGE_RARE, rare),

							replaceGravelWith(Blocks.IRON_ORE, uncommon),
							replaceGravelWith(Blocks.COBBLESTONE, uncommon),
							replaceGravelWith(Blocks.STONE, uncommon),

							replaceGravelWith(Blocks.COAL_ORE, common),
							replaceGravelWith(CCBlocks.FRAGILE_STONE.get(), common),
							archyLootProcessor(CCLootTables.FORGE_COMMON, common)
					)),

					archyLootProcessor(CCLootTables.FORGE_RARE, 1),
					archyLootProcessor(CCLootTables.FORGE_COMMON, 5)
			));
		}

		private static ProcessorRule replaceGravelWith(Block block, float chance) {
			return new ProcessorRule(new RandomBlockMatchTest(Blocks.GRAVEL, chance), AlwaysTrueTest.INSTANCE, block.defaultBlockState());
		}

		private static ProcessorRule archyLootProcessor(ResourceKey<LootTable> lootTable, float chance) {
			return new ProcessorRule(new RandomBlockMatchTest(Blocks.GRAVEL, chance), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, Blocks.SUSPICIOUS_GRAVEL.defaultBlockState(), new AppendLoot(lootTable));
		}

		private static CappedProcessor archyLootProcessor(ResourceKey<LootTable> lootTable, int max) {
			return new CappedProcessor(new RuleProcessor(ImmutableList.of(new ProcessorRule(new BlockMatchTest(Blocks.GRAVEL), AlwaysTrueTest.INSTANCE, PosAlwaysTrueTest.INSTANCE, Blocks.SUSPICIOUS_GRAVEL.defaultBlockState(), new AppendLoot(lootTable)))), ConstantInt.of(max));
		}

		private static ResourceKey<StructureProcessorList> createKey(String name) {
			return ResourceKey.create(Registries.PROCESSOR_LIST, CavernsAndChasms.location(name));
		}

		private static void register(BootstrapContext<StructureProcessorList> context, ResourceKey<StructureProcessorList> key, List<StructureProcessor> processors) {
			context.register(key, new StructureProcessorList(processors));
		}
	}

	public static class CCTemplatePools {
		public static final ResourceKey<StructureTemplatePool> FORGE = createKey("forge");
		public static final ResourceKey<StructureTemplatePool> FORGE_ROOVES = createKey("forge/rooves");
		public static final ResourceKey<StructureTemplatePool> FORGE_ENTRANCES = createKey("forge/entrances");
		public static final ResourceKey<StructureTemplatePool> FORGE_FIREPLACES = createKey("forge/fireplaces");
		public static final ResourceKey<StructureTemplatePool> FORGE_ARCHAEOLOGY = createKey("forge/archaeology");
		public static final ResourceKey<StructureTemplatePool> FORGE_DECORATIONS = createKey("forge/decorations");
		public static final ResourceKey<StructureTemplatePool> FORGE_SMALL_DECORATIONS = createKey("forge/small_decorations");
		public static final ResourceKey<StructureTemplatePool> FORGE_PILE_DECORATIONS = createKey("forge/pile_decorations");

		public static final List<Entry> FORGES = List.of(of("forge", 4));
		public static final List<Entry> ROOVES = List.of(of("roof", 3));
		public static final List<Entry> ENTRANCES = List.of(of("gate", 6), of("broken_gate", 4));
		public static final List<Entry> FIREPLACES = List.of(of("fireplace", 3));
		public static final List<Entry> ARCHAEOLOGY = List.of(of("gravel_pile", 32));
		public static final List<Entry> DECORATIONS = List.of(of("oak_platform", 8), of("oak_shelf", 2), of("tnt_pile", 3));
		public static final List<Entry> SMALL_DECORATIONS = List.of(of("empty", 1, 22), of("cauldron", 1), of("furnace", 1), of("blast_furnace", 1), of("damaged_anvil", 1), of("dimmer", 1), of("dimmer_scaffolding", 1), of("anvil", 1), of("tnt", 2), of("tnt_scaffolding", 2), of("water_cauldron", 3), of("scaffolding", 4));
		public static final List<Entry> PILE_DECORATIONS = List.of(of("empty", 1, 150), of("empty", 1, 150), of("empty", 1, 150), of("empty", 1, 150), of("stone_button", 1, 60), of("mushroom", 2, 3), of("cave_growths", 6, 1), of("sparkler", 2, 4), of("coal", 4, 5), of("charcoal", 4, 4), of("toolbox", 1, 8));

		public static final ResourceKey<StructureTemplatePool> VAULT = createKey("vault");
		public static final ResourceKey<StructureTemplatePool> VAULT_PILES = createKey("vault/piles");
		public static final ResourceKey<StructureTemplatePool> VAULT_CHESTS = createKey("vault/chests");
		public static final ResourceKey<StructureTemplatePool> VAULT_LIGHTS = createKey("vault/lights");

		public static final List<Entry> VAULTS = List.of(of("vault", 5));
		public static final List<Entry> PILES = List.of(of("pile", 48));
		public static final List<Entry> CHESTS = List.of(of("empty", 1), of("chest", 1, 2));
		public static final List<Entry> LIGHTS = List.of(of("candle", 8));

		public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
			Holder<StructureTemplatePool> empty = context.lookup(Registries.TEMPLATE_POOL).getOrThrow(Pools.EMPTY);

			createPool(context, FORGE, empty, FORGES);
			createPool(context, FORGE_ROOVES, empty, ROOVES);
			createPool(context, FORGE_ENTRANCES, empty, ENTRANCES);
			createPool(context, FORGE_FIREPLACES, empty, FIREPLACES);
			createPool(context, FORGE_ARCHAEOLOGY, empty, ARCHAEOLOGY);
			createPool(context, FORGE_DECORATIONS, empty, DECORATIONS);
			createPool(context, FORGE_SMALL_DECORATIONS, empty, SMALL_DECORATIONS);
			createPool(context, FORGE_PILE_DECORATIONS, empty, PILE_DECORATIONS);

			createPool(context, VAULT, empty, VAULTS);
			createPool(context, VAULT_PILES, empty, PILES);
			createPool(context, VAULT_CHESTS, empty, CHESTS);
			createPool(context, VAULT_LIGHTS, empty, LIGHTS);
		}

		public static void createPool(BootstrapContext<StructureTemplatePool> context, ResourceKey<StructureTemplatePool> key, Holder<StructureTemplatePool> empty, List<Entry> strs) {
			boolean processor = FORGE_ARCHAEOLOGY.equals(key);
			Reference<StructureProcessorList> archyProcessor = context.lookup(Registries.PROCESSOR_LIST).getOrThrow(CCProcessorLists.FORGE_ARCHAEOLOGY);

			List<Pair<Function<Projection, ? extends StructurePoolElement>, Integer>> list = Lists.newArrayList();
			for (Entry entry : strs) {
				if (entry.name().equals("empty")) {
					list.add(Pair.of(EmptyPoolElement.empty(), entry.weight()));
				} else {
					for (int i = 1; i <= entry.count(); i++) {
						String name = key.location() + "/" + entry.name() + "_" + i;
						list.add(Pair.of(processor ? LegacySinglePoolElement.single(name, archyProcessor) : LegacySinglePoolElement.single(name), entry.weight()));
					}
				}
			}

			context.register(key, new StructureTemplatePool(empty, ImmutableList.copyOf(list), StructureTemplatePool.Projection.RIGID));
		}

		public static Entry of(String name, int count, int weight) {
			return new Entry(name, count, weight);
		}

		public static Entry of(String name, int count) {
			return new Entry(name, count);
		}

		public record Entry(String name, int count, int weight) {

			public Entry(String name, int count) {
				this(name, count, 1);
			}
		}

		public static ResourceKey<StructureTemplatePool> createKey(String name) {
			return ResourceKey.create(Registries.TEMPLATE_POOL, CavernsAndChasms.location(name));
		}
	}

	public static class CCStructures {
		public static final ResourceKey<Structure> MINESHAFT_LUSH = createKey("mineshaft_lush");
		public static final ResourceKey<Structure> MINESHAFT_ICE = createKey("mineshaft_ice");

		public static final ResourceKey<Structure> TIN_MONOLITH = createKey("tin_monolith");
		public static final ResourceKey<Structure> FORGE = createKey("forge");
		public static final ResourceKey<Structure> VAULT = createKey("vault");

		public static void bootstrap(BootstrapContext<Structure> context) {
			HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
			HolderGetter<StructureTemplatePool> pools = context.lookup(Registries.TEMPLATE_POOL);

			context.register(MINESHAFT_LUSH, new LushMineshaftStructure(new StructureSettings(biomes.getOrThrow(CCBiomeTags.HAS_MINESHAFT_LUSH), Map.of(), Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.NONE), Type.LUSH));
			context.register(MINESHAFT_ICE, new LushMineshaftStructure(new StructureSettings(biomes.getOrThrow(CCBiomeTags.HAS_MINESHAFT_ICE), Map.of(), Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.NONE), Type.ICE));

			context.register(FORGE, new JigsawStructure(
					new StructureSettings(biomes.getOrThrow(CCBiomeTags.HAS_FORGE), Map.of(), Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.BEARD_THIN),
					pools.getOrThrow(CCTemplatePools.FORGE), Optional.empty(), 6, UniformHeight.of(VerticalAnchor.absolute(-48), VerticalAnchor.absolute(16)),
					false, Optional.empty(), 80, List.of(), DimensionPadding.ZERO, LiquidSettings.IGNORE_WATERLOGGING));

			context.register(VAULT, new JigsawStructure(
					new StructureSettings(biomes.getOrThrow(CCBiomeTags.HAS_VAULT), Map.of(), Decoration.UNDERGROUND_STRUCTURES, TerrainAdjustment.BURY),
					pools.getOrThrow(CCTemplatePools.VAULT), Optional.empty(), 6, UniformHeight.of(VerticalAnchor.absolute(-60), VerticalAnchor.absolute(-16)),
					false, Optional.empty(), 80, List.of(), DimensionPadding.ZERO, LiquidSettings.IGNORE_WATERLOGGING));

			context.register(TIN_MONOLITH, new TinMonolithStructure(new StructureSettings(biomes.getOrThrow(CCBiomeTags.HAS_TIN_MONOLITH), Map.of(), GenerationStep.Decoration.RAW_GENERATION, TerrainAdjustment.NONE)));
		}

		public static ResourceKey<Structure> createKey(String name) {
			return ResourceKey.create(Registries.STRUCTURE, CavernsAndChasms.location(name));
		}
	}

	public static class CCStructureSets {
		public static final ResourceKey<StructureSet> FORGES = createKey("forges");
		public static final ResourceKey<StructureSet> VAULTS = createKey("vaults");
		public static final ResourceKey<StructureSet> TIN_MONOLITHS = createKey("tin_monoliths");

		public static void bootstrap(BootstrapContext<StructureSet> context) {
			HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);

			context.register(FORGES, new StructureSet(structures.getOrThrow(CCStructures.FORGE), new RandomSpreadStructurePlacement(16, 6, RandomSpreadType.LINEAR, 294502589)));
			context.register(VAULTS, new StructureSet(structures.getOrThrow(CCStructures.VAULT), new RandomSpreadStructurePlacement(32, 12, RandomSpreadType.LINEAR, 5123513)));
			context.register(TIN_MONOLITHS, new StructureSet(structures.getOrThrow(CCStructures.TIN_MONOLITH), new RandomSpreadStructurePlacement(TinMonolithStructure.SPACING, TinMonolithStructure.SEPARATION, RandomSpreadType.TRIANGULAR, TinMonolithStructure.SALT)));
		}

		public static ResourceKey<StructureSet> createKey(String name) {
			return ResourceKey.create(Registries.STRUCTURE_SET, CavernsAndChasms.location(name));
		}
	}
}