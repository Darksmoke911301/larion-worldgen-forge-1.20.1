package com.badgerson.larion;

import com.badgerson.larion.density_function_types.*;
import com.mojang.serialization.Codec;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@Mod(Constants.MOD_ID)
public class LarionMod {

	// No-arg constructor required by Forge 1.20.1
	public LarionMod() {
		this(FMLJavaModLoadingContext.get().getModEventBus());
	}

	private static final DeferredRegister<Codec<? extends DensityFunction>> DENSITY_FUNCTION_TYPES = DeferredRegister
			.create(Registries.DENSITY_FUNCTION_TYPE, Constants.MOD_ID);

	public static final RegistryObject<Codec<? extends DensityFunction>> DIV = DENSITY_FUNCTION_TYPES.register("div",
			() -> (Codec<? extends DensityFunction>) (Codec<?>) Division.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> SQRT = DENSITY_FUNCTION_TYPES
			.register("sqrt", () -> (Codec<? extends DensityFunction>) (Codec<?>) Sqrt.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> SIGNUM = DENSITY_FUNCTION_TYPES
			.register("signum", () -> (Codec<? extends DensityFunction>) (Codec<?>) Signum.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> SINE = DENSITY_FUNCTION_TYPES
			.register("sine", () -> (Codec<? extends DensityFunction>) (Codec<?>) Sine.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> X_COORD = DENSITY_FUNCTION_TYPES
			.register("x", () -> (Codec<? extends DensityFunction>) (Codec<?>) XCoord.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> Z_COORD = DENSITY_FUNCTION_TYPES
			.register("z", () -> (Codec<? extends DensityFunction>) (Codec<?>) ZCoord.CODEC.codec());

	public static final RegistryObject<Codec<? extends DensityFunction>> FLAT_DOMAIN_WARP = DENSITY_FUNCTION_TYPES
			.register("flat_domain_warp", () -> (Codec<? extends DensityFunction>) (Codec<?>) FlatDomainWarp.CODEC.codec());

	private static final DeferredRegister<Codec<? extends SurfaceRules.ConditionSource>> MATERIAL_CONDITIONS = DeferredRegister
			.create(Registries.MATERIAL_CONDITION, Constants.MOD_ID);

	@SuppressWarnings("unchecked")
	public static final RegistryObject<Codec<? extends SurfaceRules.ConditionSource>> SOMEWHAT_STEEP = MATERIAL_CONDITIONS
			.register("somewhat_steep", () -> (Codec<? extends SurfaceRules.ConditionSource>) (Codec<?>) SomewhatSteepMaterialCondition.CODEC.codec());

	public LarionMod(IEventBus modEventBus) {
		DENSITY_FUNCTION_TYPES.register(modEventBus);
		MATERIAL_CONDITIONS.register(modEventBus);

		// Use Forge to bootstrap the Common mod.
		CommonClass.init();
	}
}
