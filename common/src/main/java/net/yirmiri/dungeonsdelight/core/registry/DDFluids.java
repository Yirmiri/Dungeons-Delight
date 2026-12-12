package net.yirmiri.dungeonsdelight.core.registry;

import net.azurune.runiclib.core.platform.RLServices;
import net.minecraft.world.level.material.Fluid;
import net.yirmiri.dungeonsdelight.DungeonsDelight;
import net.yirmiri.dungeonsdelight.common.block.PutresceFluid;

import java.util.function.Supplier;

public class DDFluids {
    public static final Supplier<Fluid> PUTRESCE_SOURCE = register(DungeonsDelight.MOD_ID, "putresce", PutresceFluid.Source::new);
    public static final Supplier<Fluid> FLOWING_PUTRESCE = register(DungeonsDelight.MOD_ID, "flowing_putresce", PutresceFluid.Flowing::new);

    public static <T extends Fluid> Supplier<T> register(String modid, String id, Supplier<T> supplier) {
        return RLServices.REGISTRY.registerFluid(modid, id, supplier);
    }

    public static void load() {
    }
}
