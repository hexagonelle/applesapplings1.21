package net.hexagonelle.applesaplings.modclasses.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

public record CompostableData(double compostChance) {
	public static final Codec<CompostableData> CODEC = RecordCodecBuilder.create(
		instance -> instance.group(
			Codec.DOUBLE.fieldOf("chance").forGetter(CompostableData::compostChance)
		).apply(instance, CompostableData::new)
	);

	public static final DataMapType<Item,CompostableData> COMPOSTABLE_DATA = DataMapType.builder(
		ResourceLocation.fromNamespaceAndPath("neoforge","compostables"),
		Registries.ITEM,
		CompostableData.CODEC
	).build();
}
