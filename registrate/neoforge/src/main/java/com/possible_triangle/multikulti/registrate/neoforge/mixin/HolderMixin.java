package com.possible_triangle.multikulti.registrate.neoforge.mixin;

import com.possible_triangle.multikulti.registrate.HolderExtensions;
import net.minecraft.core.Holder;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Holder.class)
public interface HolderMixin<T> extends HolderExtensions<T> {

}
