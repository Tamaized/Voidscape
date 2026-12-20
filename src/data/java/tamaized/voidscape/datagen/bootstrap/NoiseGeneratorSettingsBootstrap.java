package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.*;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunctions;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.StoneDepthCondition;
import net.minecraft.world.level.levelgen.material.condition.WaterCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.synth.BlendedNoise;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBiomes;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.ModDimensions;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class NoiseGeneratorSettingsBootstrap implements IBootstrap {

	@Autowired
	private ModDimensions dimensions;

	@Autowired
	private ModBiomes biomes;

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Nullable
	private Holder<NoiseGeneratorSettings> VOID;

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		bootstrap(gatherer, false);
	}

	public void bootstrap(DatapackRegistryGatherer gatherer, boolean withAether) {
		gatherer.add(Registries.NOISE_SETTINGS, context -> {
			HolderGetter<Biome> biomeLookup = context.lookup(Registries.BIOME);
			List<MaterialRule> surfaceRules = new ArrayList<>(Arrays.asList(
				MaterialRules.ifTrue(
					MaterialRules.isBiome(biomeLookup, biomes.OVERWORLD),
					MaterialRules.sequence(
						ifAirAbove(MaterialRules.state(Blocks.GRASS_BLOCK.defaultBlockState())),
						MaterialRules.state(Blocks.STONE.defaultBlockState())
					)
				),
				MaterialRules.ifTrue(
					MaterialRules.isBiome(biomeLookup, biomes.NETHER),
					MaterialRules.sequence(
						ifAirAbove(MaterialRules.state(Blocks.CRIMSON_NYLIUM.defaultBlockState())),
						MaterialRules.state(Blocks.NETHERRACK.defaultBlockState())
					)
				),
				MaterialRules.ifTrue(
					MaterialRules.isBiome(biomeLookup, biomes.END),
					MaterialRules.state(Blocks.END_STONE.defaultBlockState())
				),
				MaterialRules.ifTrue(
					MaterialRules.isBiome(biomeLookup, biomes.NULL),
					MaterialRules.state(blocks.nullBiomeBlocks().NULL_BLACK.get().defaultBlockState())
				),
				MaterialRules.ifTrue(
					MaterialRules.isBiome(biomeLookup, biomes.THUNDER_FOREST),
					MaterialRules.sequence(
						ifAirAbove(MaterialRules.state(blocks.thunderForestBiomeBlocks().THUNDER_NYLIUM.get().defaultBlockState())),
						MaterialRules.state(Blocks.BEDROCK.defaultBlockState())
					)
				)
			));
			/*if (withAether) FIXME
				surfaceRules.add(SurfaceRules.ifTrue(
					SurfaceRules.isBiome(biomes.AETHER),
					SurfaceRules.sequence(
						SurfaceRules.ifTrue(
							new AirAboveConditionSource(),
							SurfaceRules.state(AetherBlocks.AETHER_GRASS_BLOCK.get().defaultBlockState())
						),
						SurfaceRules.state(AetherBlocks.HOLYSTONE.get().defaultBlockState())
					)
				));*/
			surfaceRules.add(MaterialRules.state(Blocks.BEDROCK.defaultBlockState()));
			VOID = context.register(
				ResourceKey.create(Registries.NOISE_SETTINGS, dimensions.VOID.identifier()),
				new NoiseGeneratorSettings(
					new NoiseSettings(
						0,
						256
					),
					Blocks.AIR.defaultBlockState(),
					new NoiseRouter(
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.zero(),
						DensityFunctions.mul(
							DensityFunctions.constant(0.64F),
							DensityFunctions.linearUpscale(
								DensityFunctions.blendDensity(
									DensityFunctions.lerp(
										DensityFunctions.yClampedGradient(
											232,
											256,
											1F,
											0F
										),
										-10F,
										DensityFunctions.add(
											DensityFunctions.mul(
												DensityFunctions.constant(4F),
												DensityFunctions.mul(
													DensityFunctions.constant(0.3F),
													DensityFunctions.add(
														DensityFunctions.yClampedGradient(
															-64,
															320,
															1.5F,
															-1.5F
														),
														DensityFunctions.constant(-0.81F)
													)
												).quarterNegative()
											),
											new BlendedNoise(
												0.5D,
												0.375D,
												80D,
												0.0166D,
												8D
											)
										)
									)
								),
								2,
								8
							)
						).squeeze()
					),
					Holder.direct(MaterialRules.sequence(surfaceRules)),
					List.of(),
					0,
					false,
					Optional.empty(),
					true,
					NoiseGeneratorSettings.DebugFunctions.EMPTY
				)
			);
		});
	}

	private MaterialRule ifAirAbove(MaterialRule rule) {
		return MaterialRules.ifTrue(
			new StoneDepthCondition(0, false, 0, CaveSurface.FLOOR),
			MaterialRules.ifTrue(
				new WaterCondition(0, 0, false),
				rule
			)
		);
	}

	public Holder<NoiseGeneratorSettings> getVoid(DatapackRegistryGatherer gatherer) {
		if (VOID == null)
			bootstrap(gatherer);
		return VOID;
	}

}
