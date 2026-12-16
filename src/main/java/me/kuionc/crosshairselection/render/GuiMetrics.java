package me.kuionc.crosshairselection.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

/**
 * 实际 GUI 缩放换算。
 *
 * <p>原版 {@link ScaledResolution#getScaleFactor()} 是整数，但分数缩放模组
 * （如 RightProperGUIScale）会按浮点比例设置 GUI 投影：{@code scaledWidthD}
 * 与物理分辨率之比才是真实的「每个 GUI 像素对应多少物理像素」。
 * 这里直接由投影宽度反推，整数缩放时结果与原版完全一致。
 */
public final class GuiMetrics {

    private GuiMetrics() {
    }

    /** 每个 GUI 像素对应的横向物理像素。 */
    public static float scaleX(Minecraft minecraft, ScaledResolution resolution) {
        return ratio(minecraft.displayWidth, resolution.getScaledWidth_double(),
                resolution.getScaleFactor());
    }

    /** 每个 GUI 像素对应的纵向物理像素。 */
    public static float scaleY(Minecraft minecraft, ScaledResolution resolution) {
        return ratio(minecraft.displayHeight, resolution.getScaledHeight_double(),
                resolution.getScaleFactor());
    }

    private static float ratio(int display, double scaled, int fallback) {
        if (display > 0 && scaled > 0.0D) {
            float value = (float) (display / scaled);
            if (value > 0.0F) {
                return value;
            }
        }
        return Math.max(1, fallback);
    }
}
