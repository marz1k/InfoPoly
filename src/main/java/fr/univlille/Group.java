package fr.univlille;

import com.googlecode.lanterna.TextColor.ANSI;

public enum Group {
    BRONZE(ANSI.RED_BRIGHT),
    SILVER(ANSI.WHITE_BRIGHT),
    GOLD(ANSI.YELLOW_BRIGHT),
    PLATINUM(ANSI.WHITE),
    DIAMOND(ANSI.CYAN_BRIGHT),
    RUBY(ANSI.MAGENTA_BRIGHT),
    SAPPHIRE(ANSI.BLUE_BRIGHT),
    EMERALD(ANSI.GREEN_BRIGHT);

    private ANSI color;

    Group(ANSI color) {
        this.color = color;
    }

    public ANSI getColor() {
        return this.color;
    }
}
