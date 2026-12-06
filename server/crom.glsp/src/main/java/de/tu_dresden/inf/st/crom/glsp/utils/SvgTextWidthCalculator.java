/*
 * Copyright © 2025 Nick Ruider. All rights reserved.
 * This work is licensed under the terms of the MIT license.
 * For a copy, see <https://opensource.org/licenses/MIT>.
 */
package de.tu_dresden.inf.st.crom.glsp.utils;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public final class SvgTextWidthCalculator {

    static {
        // Ensure headless mode is enabled before any AWT classes are loaded/used
        System.setProperty("java.awt.headless", "true");
    }

    /**
     * Calculates the width of a given text string when rendered with a specific
     * font size and style.
     *
     * @param text     The text to measure.
     * @param fontSize The size of the font in points.
     * @param isBold   Whether the font should be bold.
     * @param isItalic Whether the font should be italic.
     * @return The width of the text in pixels.
     */
    public static double calculateTextWidth(String text, int fontSize, boolean isBold, boolean isItalic) {
        Font font = new Font("Arial", // Default font family
                isBold ? Font.BOLD
                        : isItalic ? Font.ITALIC
                                : Font.PLAIN,
                fontSize);

        BufferedImage img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics g = img.getGraphics();
        g.setFont(font);
        FontMetrics metrics = g.getFontMetrics();

        double textWidth = metrics.getStringBounds(text, g).getWidth();
        g.dispose(); // Clean up graphics context

        return textWidth;
    }

    private SvgTextWidthCalculator() {
        // Prevent instantiation
    }
}
