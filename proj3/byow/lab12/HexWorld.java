package byow.lab12;
import org.junit.Test;
import static org.junit.Assert.*;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;
import byow.TileEngine.Tileset;

import java.util.Random;

/**
 * Draws a world consisting of hexagonal regions.
 */
public class HexWorld {
    private static int WIDTH;
    private static int HEIGHT;
    private static int RANGE;

    private static final long SEED = 2873123;
    private static final Random RANDOM = new Random(SEED);

    private static void addHexTile(TETile tile, int range, int x, int y, TETile[][] tiles) {
        int xpos = x;
        int ypos = y;
        for (int r = 0; r < range; r++) {
            xpos = x - r;
            ypos = y + r;
            for (int c = 0; c < range + 2 * r; c++) {
                tiles[xpos][ypos] = tile;
                xpos++;
            }
        }
        for (int r = 0; r < range; r++) {
            xpos = x - (range - r - 1);
            ypos = y + range + r;
            for (int c = 0; c < range + 2 * (range - r - 1); c++) {
                tiles[xpos][ypos] = tile;
                xpos++;
            }
        }
    }

    private static TETile randomTile() {
        TETile tile = TETile.colorVariant(Tileset.FLOWER, 255, 255, 255, RANDOM);
        return tile;
    }

    private static void fillHexTiles(TETile[][] tiles) {
        for (int x = 0; x < WIDTH; x += 1) {
            for (int y = 0; y < HEIGHT; y += 1) {
                tiles[x][y] = Tileset.NOTHING;
            }
        }

        for (int col = 0; col < 5; col++) {
            int distance = Math.abs(col - 2);
            int count = 5 - distance;                    // 3, 4, 5, 4, 3
            int x = RANGE - 1 + col * (2 * RANGE - 1);
            int y = distance * RANGE;                   // 6, 3, 0, 3, 6

            for (int i = 0; i < count; i++) {
                addHexTile(randomTile(), RANGE, x, y, tiles);
                y += 2 * RANGE;
            }
        }
    }

    public static void main(String[] args) {
        RANGE = 3;
        WIDTH = 5 * RANGE + 6 * (RANGE - 1);
        HEIGHT = 10 * RANGE;

        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        TETile[][] hexTiles = new TETile[WIDTH][HEIGHT];
        fillHexTiles(hexTiles);

        ter.renderFrame(hexTiles);
    }
}
