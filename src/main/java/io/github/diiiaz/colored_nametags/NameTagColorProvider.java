package io.github.diiiaz.colored_nametags;

import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.item.Items;
import net.minecraft.util.math.ColorHelper;

public class NameTagColorProvider {

    public static final int DEFAULT_NAME_TAG_ITEM_COLOR = 15124364; // NameTag item color
    public static final int DEFAULT_NAME_COLOR = ColorHelper.Argb.getArgb(255, 255, 255); // white

    public static void register() {
        ColorProviderRegistry.ITEM.register((stack, tintIndex) -> tintIndex > 0 ? -1 : ColorHelper.Argb.fullAlpha(DyedColorComponent.getColor(stack, DEFAULT_NAME_TAG_ITEM_COLOR)), Items.NAME_TAG);
    }
}
