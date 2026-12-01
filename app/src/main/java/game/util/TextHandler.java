package game.util;

import java.util.List;
import java.util.ArrayList;

public class TextHandler {

    public static List<Sprite> genText(String sequence, Texture font, float x, float y, float sizeX, float sizeY, float textSize) {
        List<Sprite> sprites = new ArrayList<>();
        float relativeX = 0;
        float relativeY = 0;
        float xLeft = x - (sizeX / 1.2f);
        float xRight = xLeft + textSize;
        for (int i = 0; i < sequence.length(); i++) {
            char c = sequence.charAt(i);
            switch (c) {
                case 'a', 'm', 'y', ':' ->
                    relativeX = 0;
                case 'b', 'n', 'z', '.' ->
                    relativeX = 1;
                case 'c', 'o', '0', '-' ->
                    relativeX = 2;
                case 'd', 'p', '1', '~' ->
                    relativeX = 3;
                case 'e', 'q', '2', '!' ->
                    relativeX = 4;
                case 'f', 'r', '3', ' ' ->
                    relativeX = 5;
                case 'g', 's', '4', ';' ->
                    relativeX = 6;
                case 'h', 't', '5', '\'' ->
                    relativeX = 7;
                case 'i', 'u', '6', '"' ->
                    relativeX = 8;
                case 'j', 'v', '7' ->
                    relativeX = 9;
                case 'k', 'w', '8' ->
                    relativeX = 10;
                case 'l', 'x', '9' ->
                    relativeX = 11;
                default ->
                    relativeX = 11;
            }
            switch (c) {
                case 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l' ->
                    relativeY = 0;
                case 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x' ->
                    relativeY = 1;
                case 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' ->
                    relativeY = 2;
                case ':', '.', '-', '~', '!', ' ', ';', '\'', '"' ->
                    relativeY = 3;
                default ->
                    relativeY = 3;
            }
            float[] positions = new float[]{
                xLeft, y + (sizeY / 2), 0,
                xLeft, y - (sizeY / 2), 0,
                xRight, y - (sizeY / 2), 0,
                xRight, y + (sizeY / 2), 0};
            float[] texture = new float[]{
                relativeX / 12f, relativeY / 4, 0,
                relativeX / 12f, (relativeY + 1) / 4, 0,
                (relativeX + 1) / 12, (relativeY + 1) / 4, 0,
                (relativeX + 1) / 12, relativeY / 4, 0};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            sprites.add(new Sprite(font, mesh));
            xLeft = xRight;
            xRight = xLeft + textSize;
        }
        return sprites;
    } // genText

} // TextHandler
