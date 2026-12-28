package io.github.b077as.smartjp;

import java.time.Duration;

import io.github.b077as.jolt.Placeholder;
import io.github.b077as.jolt.Placeholder.Block;

/**
 * What the desktop window shows while the web view starts (Jolt's {@link Placeholder}, drawn by the operating system): the frame of
 * the app, so the window is on screen a fraction of a second after launch and the page then fills in the same places.
 *
 * <p>Mirrors the fixed geometry of {@code AppLayout.vue}: the 208px sidebar with the wordmark, the two links (Flashcards, the start
 * page, marked) and Settings at the bottom. The colours are the tokens of {@code base.css}; change them together. The page area
 * stays empty.
 */
final class Skeleton {

    private static final int PAPER = 0xF7F7F5;
    private static final int TINT = 0xEBEBE8;
    private static final int LINE = 0xDEDEDA;
    private static final int SIDEBAR = 208;

    private Skeleton() {
    }

    static Placeholder of(Duration revealTimeout) {
        return Placeholder.create()
                .withBackgroundColor(PAPER)
                .withRevealTimeout(revealTimeout)
                .withBlock(Block.of(LINE).left(SIDEBAR - 1).top(0).bottom(0).width(1))
                // the wordmark: logo and name
                .withBlock(Block.at(14, 22, 32, 32, LINE).radius(6))
                .withBlock(Block.at(54, 32, 84, 12, LINE).radius(2))
                // Flashcards (the current page) and Characters
                .withBlock(Block.at(14, 76, 180, 36, TINT).radius(4))
                .withBlock(Block.at(24, 85, 18, 18, LINE).radius(3))
                .withBlock(Block.at(52, 89, 74, 10, LINE).radius(2))
                .withBlock(Block.at(24, 125, 18, 18, LINE).radius(3))
                .withBlock(Block.at(52, 129, 72, 10, LINE).radius(2))
                // Settings, at the bottom
                .withBlock(Block.of(LINE).left(24).bottom(31).width(18).height(18).radius(3))
                .withBlock(Block.of(LINE).left(52).bottom(35).width(54).height(10).radius(2));
    }
}
