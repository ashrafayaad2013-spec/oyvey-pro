
package me.alpha432.oyvey.features.modules.hud;

import me.alpha432.oyvey.event.impl.render.Render2DEvent;
import me.alpha432.oyvey.features.modules.client.HudModule;
import me.alpha432.oyvey.features.settings.Setting;
import org.joml.Vector2f;

import java.awt.Color;

public class PerformanceHudModule extends HudModule {

    private static final int WIDTH = 106;
    private static final int HEIGHT = 53;

    public final Setting<Boolean> backgroundEnabled =
            bool("Background", true);

    public final Setting<Color> background =
            color("BackgroundColor", 18, 18, 24, 210);

    public final Setting<Color> accent =
            color("Accent", 170, 130, 255, 255);

    public PerformanceHudModule() {
        super("PerformanceHUD", "Displays FPS and coordinates",
                WIDTH, HEIGHT);

        // Default position: near the top-right corner.
        pos.setValue(new Vector2f(0.86f, 0.04f));
    }

    @Override
    protected void render(Render2DEvent e) {
        setWidth(WIDTH);
        setHeight(HEIGHT);

        super.render(e);

        if (nullCheck()) return;

        int x = (int) getX();
        int y = (int) getY();

        int white = Color.WHITE.getRGB();
        int muted = new Color(165, 165, 175).getRGB();
        int accentColor = accent.getValue().getRGB();

        // Background
        if (backgroundEnabled.getValue()) {
            e.getContext().fill(
                    x, y, x + WIDTH, y + HEIGHT,
                    background.getValue().getRGB()
            );

            // Accent strip
            e.getContext().fill(
                    x, y, x + 2, y + HEIGHT,
                    accentColor
            );
        }

        // FPS row
        String fps = String.valueOf(mc.getFps());

        e.getContext().drawString(
                mc.font, "FPS",
                x + 7, y + 5, accentColor
        );

        e.getContext().drawString(
                mc.font, fps,
                x + WIDTH - 7 - mc.font.width(fps),
                y + 5, white
        );

        // Separator
        e.getContext().fill(
                x + 6, y + 17, x + WIDTH - 6, y + 18,
                new Color(100, 100, 115, 150).getRGB()
        );

        // Coordinates
        drawCoordinate(e, "X", mc.player.getBlockX(), x, y + 21, muted, white);
        drawCoordinate(e, "Y", mc.player.getBlockY(), x, y + 31, muted, white);
        drawCoordinate(e, "Z", mc.player.getBlockZ(), x, y + 41, muted, white);
    }

    private void drawCoordinate(
            Render2DEvent e,
            String label,
            int value,
            int x,
            int y,
            int labelColor,
            int valueColor
    ) {
        String coordinate = String.valueOf(value);

        e.getContext().drawString(
                mc.font, label,
                x + 7, y, labelColor
        );

        e.getContext().drawString(
                mc.font, coordinate,
                x + WIDTH - 7 - mc.font.width(coordinate),
                y, valueColor
        );
    }
}
